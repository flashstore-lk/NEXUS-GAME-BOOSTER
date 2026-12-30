package com.nexus.gamebooster
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.BatteryManager
import java.util.Locale
object BatteryInfo{
 fun read(c:Context):Pair<String,String>{
  val i=c.registerReceiver(null,IntentFilter(Intent.ACTION_BATTERY_CHANGED))
  val l=i?.getIntExtra(BatteryManager.EXTRA_LEVEL,-1)?:-1;val s=i?.getIntExtra(BatteryManager.EXTRA_SCALE,100)?:100
  val pct=if(l>=0&&s>0)"${l*100/s}%" else "N/A"
  val t=i?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE,-1)?:-1
  val temp=if(t>=0)String.format(Locale.US,"%.1f°C",t/10f) else "N/A"
  return pct to temp
 }
}
object NetworkInfo{
 fun read(c:Context):String{
  val m=c.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
  val n=m.activeNetwork?:return "Offline";val x=m.getNetworkCapabilities(n)?:return "Unavailable"
  return when{ x.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)->"Wi-Fi";x.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)->"Mobile data";x.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)->"Ethernet";else->"Connected" }
 }
}