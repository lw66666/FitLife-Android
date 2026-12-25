package com.fitlife.app;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.DocumentsContract;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.widget.Toast;
import android.Manifest;
import android.content.pm.PackageManager;

import java.io.OutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class MainActivity extends Activity {
    private static final int CREATE_BACKUP=11, OPEN_BACKUP=12, REQUEST_NOTIFY=13;
    private WebView webView;
    private ValueCallback<Uri[]> fileCallback;
    private String pendingBackup;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        webView = new WebView(this);
        setContentView(webView);
        WebSettings s=webView.getSettings();
        s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
        s.setAllowFileAccess(true); s.setAllowContentAccess(true);
        s.setAllowFileAccessFromFileURLs(false);
        s.setAllowUniversalAccessFromFileURLs(false);
        if (Build.VERSION.SDK_INT >= 26) s.setSafeBrowsingEnabled(true);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        webView.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (url == null) return true;
                Uri uri = Uri.parse(url);
                String scheme = uri.getScheme();
                if ("file".equalsIgnoreCase(scheme) || "about".equalsIgnoreCase(scheme)) return false;
                if ("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) {
                    try {
                        Intent external = new Intent(Intent.ACTION_VIEW, uri);
                        startActivity(external);
                    } catch (Exception ignored) { }
                }
                return true;
            }
        });
        webView.setWebChromeClient(new WebChromeClient(){
            @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams params){
                if(fileCallback!=null) fileCallback.onReceiveValue(null);
                fileCallback=cb;
                Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                String[] accepted = params.getAcceptTypes();
                String mime = "*/*";
                if (accepted != null && accepted.length > 0) {
                    for (String candidate : accepted) {
                        if (candidate != null && !candidate.trim().isEmpty()) { mime = candidate; break; }
                    }
                }
                i.setType(mime);
                i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                startActivityForResult(i,OPEN_BACKUP);
                return true;
            }
        });
        webView.addJavascriptInterface(new Bridge(),"AndroidBridge");
        webView.loadUrl("file:///android_asset/index.html");
        requestNotificationPermission();
    }

    private void requestNotificationPermission(){
        if(Build.VERSION.SDK_INT>=33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},REQUEST_NOTIFY);
    }

    public class Bridge {
        @JavascriptInterface public void exportBackup(String json){
            pendingBackup=json;
            runOnUiThread(()->{
                Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("application/json");
                i.putExtra(Intent.EXTRA_TITLE,"FitLife-backup.json");
                startActivityForResult(i,CREATE_BACKUP);
            });
        }
        @JavascriptInterface public void scheduleReminder(String title,String body,int hour,int minute,int id){
            runOnUiThread(()->{
                AlarmManager am=(AlarmManager)getSystemService(Context.ALARM_SERVICE);
                Intent i=new Intent(MainActivity.this,ReminderReceiver.class);
                i.putExtra("title",title); i.putExtra("body",body); i.putExtra("id",id);
                PendingIntent pi=PendingIntent.getBroadcast(MainActivity.this,id,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
                java.util.Calendar c=java.util.Calendar.getInstance();
                c.set(java.util.Calendar.HOUR_OF_DAY,hour); c.set(java.util.Calendar.MINUTE,minute); c.set(java.util.Calendar.SECOND,0);
                if(c.getTimeInMillis()<=System.currentTimeMillis()) c.add(java.util.Calendar.DAY_OF_MONTH,1);
                if(Build.VERSION.SDK_INT>=23) am.setInexactRepeating(AlarmManager.RTC_WAKEUP,c.getTimeInMillis(),AlarmManager.INTERVAL_DAY,pi);
                else am.setRepeating(AlarmManager.RTC_WAKEUP,c.getTimeInMillis(),AlarmManager.INTERVAL_DAY,pi);
                Toast.makeText(MainActivity.this,"每日提醒已设置",Toast.LENGTH_SHORT).show();
            });
        }
    }

    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){
        super.onActivityResult(requestCode,resultCode,data);
        if(requestCode==CREATE_BACKUP && resultCode==RESULT_OK && data!=null && pendingBackup!=null){
            try(OutputStream out=getContentResolver().openOutputStream(data.getData())){
                out.write(pendingBackup.getBytes(StandardCharsets.UTF_8));
                Toast.makeText(this,"备份已保存",Toast.LENGTH_LONG).show();
            }catch(Exception e){Toast.makeText(this,"保存备份失败",Toast.LENGTH_LONG).show();}
            pendingBackup=null;
        } else if(requestCode==OPEN_BACKUP){
            if(fileCallback!=null){
                Uri[] result=(resultCode==RESULT_OK && data!=null && data.getData()!=null)?new Uri[]{data.getData()}:null;
                fileCallback.onReceiveValue(result); fileCallback=null;
            }
        }
    }

    @Override public void onBackPressed(){ if(webView!=null && webView.canGoBack()) webView.goBack(); else super.onBackPressed(); }
}