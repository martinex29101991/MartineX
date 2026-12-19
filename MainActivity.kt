package pl.martinex.muzyka
import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.*
class MainActivity: Activity(){
 override fun onCreate(b:Bundle?){ super.onCreate(b)
  val tracks=listOf(
   "Gravity of Love - MartineX" to "",
   "Independence - Regained 1918" to "https://youtu.be/phR_UkXNdF0",
   "Wspieraj Mnie Zawsze (Martinex Remix 2024)" to "",
   "Taka właśnie jestem - MartineX" to "",
   "Nowy Numer - MartineX" to "https://soundfiles.eu/obj3jM9bAmDx/file")
  val root=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setBackgroundColor(Color.rgb(10,6,28));setPadding(48,64,48,48)}
  root.addView(TextView(this).apply{text="MARTINEX";textSize=34f;setTextColor(Color.WHITE);gravity=Gravity.CENTER})
  root.addView(TextView(this).apply{text="Moja Muzyka • Trance / EDM";textSize=16f;setTextColor(Color.rgb(255,110,220));gravity=Gravity.CENTER})
  val now=TextView(this).apply{text="Wybierz utwór";textSize=20f;setTextColor(Color.WHITE);setPadding(0,48,0,24)}
  root.addView(now)
  tracks.forEach{(title,url)-> root.addView(Button(this).apply{text=title;setOnClickListener{now.text="▶ "+title; if(url.isNotEmpty()) startActivity(Intent(Intent.ACTION_VIEW,Uri.parse(url)))}})}
  setContentView(ScrollView(this).apply{addView(root)})
 }
}
