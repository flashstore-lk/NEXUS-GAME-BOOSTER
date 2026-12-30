package com.nexus.gamebooster
import android.content.Context
import android.content.Intent
data class LaunchApp(val name:String,val intent:Intent?)
object GameApps{
 fun load(c:Context):List<LaunchApp>{
  val q=Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
  return c.packageManager.queryIntentActivities(q,0).map{r->LaunchApp(r.loadLabel(c.packageManager).toString(),c.packageManager.getLaunchIntentForPackage(r.activityInfo.packageName))}
   .filter{it.intent!=null}.distinctBy{it.name.lowercase()}.sortedBy{it.name.lowercase()}
 }
}