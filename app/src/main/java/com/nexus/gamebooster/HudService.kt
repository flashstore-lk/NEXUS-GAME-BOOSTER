package com.nexus.gamebooster
import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView
class HudService:Service(){
 private var wm:WindowManager?=null;private var view:TextView?=null
 override fun onCreate(){super.onCreate();wm=getSystemService(WINDOW_SERVICE) as WindowManager
  view=TextView(this).apply{text="NEXUS • HUD ACTIVE";textSize=12f;setTextColor(android.graphics.Color.WHITE);setBackgroundColor(android.graphics.Color.rgb(35,48,75));setPadding(22,15,22,15)}
  val p=WindowManager.LayoutParams(WindowManager.LayoutParams.WRAP_CONTENT,WindowManager.LayoutParams.WRAP_CONTENT,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,PixelFormat.TRANSLUCENT).apply{gravity=Gravity.TOP or Gravity.END;x=18;y=140}
  runCatching{wm?.addView(view,p)}
 }
 override fun onDestroy(){runCatching{view?.let{wm?.removeView(it)}};view=null;super.onDestroy()}
 override fun onBind(intent:Intent?):IBinder?=null
}