package ir.hodhod.tasks;
import android.app.*;import android.content.*;import android.os.*;import org.json.*;
public class Alarms {
 static PendingIntent pi(Context c,int id,int type){return PendingIntent.getBroadcast(c,id*2+type,new Intent(c,AlarmReceiver.class).putExtra("id",id).putExtra("type",type),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);}
 static void cancel(Context c,int id){AlarmManager a=c.getSystemService(AlarmManager.class);for(int i=0;i<2;i++)a.cancel(pi(c,id,i));}
 static void schedule(Context c,JSONObject t){int id=t.optInt("id");cancel(c,id);if(!Store.active(t)||!t.optBoolean("alarm",true))return;long start=t.optLong("start");long[] times={t.optLong("reminder",0),start};AlarmManager a=c.getSystemService(AlarmManager.class);for(int i=0;i<2;i++){if(times[i]<=System.currentTimeMillis()||(i==0&&times[0]==times[1]))continue;PendingIntent p=pi(c,id,i);try{if(Build.VERSION.SDK_INT<31||a.canScheduleExactAlarms())a.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,times[i],p);else a.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,times[i],p);}catch(SecurityException ex){a.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,times[i],p);}}}
 static void all(Context c){JSONArray a=Store.tasks(c);for(int i=0;i<a.length();i++)schedule(c,a.optJSONObject(i));}
}
