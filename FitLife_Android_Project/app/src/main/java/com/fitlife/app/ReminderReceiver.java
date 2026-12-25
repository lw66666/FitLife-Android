package com.fitlife.app;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import androidx.core.app.NotificationCompat;

public class ReminderReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context context, Intent intent){
  String title=intent.getStringExtra("title"); String body=intent.getStringExtra("body");
  NotificationManager nm=(NotificationManager)context.getSystemService(Context.NOTIFICATION_SERVICE);
  if(Build.VERSION.SDK_INT>=26) nm.createNotificationChannel(new NotificationChannel("fitlife_reminders","FitLife提醒",NotificationManager.IMPORTANCE_DEFAULT));
  android.app.Notification n=new NotificationCompat.Builder(context,"fitlife_reminders")
   .setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle(title==null?"FitLife":title)
   .setContentText(body==null?"记得完成今天的计划":body).setAutoCancel(true).build();
  nm.notify(intent.getIntExtra("id",100),n);
 }
}