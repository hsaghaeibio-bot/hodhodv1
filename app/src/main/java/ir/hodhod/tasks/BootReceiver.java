package ir.hodhod.tasks; import android.content.*; public class BootReceiver extends BroadcastReceiver {public void onReceive(Context c,Intent i){Alarms.all(c);}}
