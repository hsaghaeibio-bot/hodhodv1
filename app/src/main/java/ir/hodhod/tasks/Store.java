package ir.hodhod.tasks;
import android.content.*; import org.json.*; import java.util.*;
public class Store {
 static final String[][] DEFAULTS={{"خانه","خرید","نظافت","آشپزی","بچه‌داری","تعمیرات","ترمیم ساختمان","باغچه","قبوض","خانواده","هزینه‌ها"},{"دانشگاه","کلاس درس","امور آموزشی","امور پژوهشی","دانشجویان","پایان‌نامه","مقالات","داوری","امتحانات","طرح پژوهشی","آزمایشگاه","مکاتبات","کارگاه","همایش"},{"جلسات","داخلی","خارجی","آنلاین","مدیریتی","پژوهشی","آموزشی","صنعت","مذاکرات","صورت‌جلسه","پیگیری مصوبات"},{"امور شغلی","درخواست","پیگیری","انجام","مکاتبات","قراردادها","مالی","اداری","گزارش‌ها","پروژه‌ها","مشتریان","مشاوره","مأموریت"},{"سلامت","بهداشت","تغذیه","درمان","ورزش","تفریح","میهمانی","دارو","خواب","پزشک","آزمایش","دندانپزشکی","پیاده‌روی","سفر"},{"خودرو","تعویض روغن","سرویس دوره‌ای","بیمه","معاینه فنی","تعمیرات","سوخت‌گیری","کارواش","لاستیک","فیلتر","باتری","عوارض","جرایم","مدارک"}};
 static android.content.SharedPreferences prefs(Context c){return c.getSharedPreferences("hodhod",0);}
 static JSONArray tasks(Context c){try{return new JSONArray(prefs(c).getString("tasks","[]"));}catch(Exception e){return new JSONArray();}}
 static void save(Context c,JSONArray a){prefs(c).edit().putString("tasks",a.toString()).commit();}
 static JSONArray cats(Context c){try{String s=prefs(c).getString("cats",null);if(s!=null)return new JSONArray(s);JSONArray a=new JSONArray();for(String[] row:DEFAULTS){JSONArray r=new JSONArray();for(String x:row)r.put(x);a.put(r);}return a;}catch(Exception e){return new JSONArray();}}
 static JSONObject get(Context c,int id){JSONArray a=tasks(c);for(int i=0;i<a.length();i++){JSONObject t=a.optJSONObject(i);if(t!=null&&t.optInt("id")==id)return t;}return null;}
 static void put(Context c,JSONObject t){JSONArray a=tasks(c);for(int i=0;i<a.length();i++)if(a.optJSONObject(i).optInt("id")==t.optInt("id")){try{a.put(i,t);}catch(Exception e){}save(c,a);return;}a.put(t);save(c,a);}
 static void set(JSONObject t,String k,Object v){try{t.put(k,v);}catch(Exception e){throw new IllegalArgumentException(e);}}
 static int id(Context c){int n=prefs(c).getInt("next",1);prefs(c).edit().putInt("next",n+1).commit();return n;}
 static boolean active(JSONObject t){return !Arrays.asList("تکمیل‌شده","لغوشده","بایگانی").contains(t.optString("status"));}
}
