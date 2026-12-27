package com.abdulrouf.paisaykisamajh

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.util.Locale

data class Lesson(val title: String, val body: String, val question: String, val options: List<String>, val answer: Int)

private val lessons = listOf(
 Lesson("1. Har insan paisay ko alag dekhta hai","Har shakhs ka paisay ke saath tajurba mukhtalif hota hai. Kisi ne tangi dekhi hoti hai aur koi asani mein bara hota hai. Isi liye log risk, bachat aur kharch ko alag nazar se dekhte hain. Apne faislay apni zarooriyat aur halaat samajh kar karein; doosron ki zindagi ki naqal na karein.","Paisay ke faislay karte waqt sab se pehle kya samajhna chahiye?",listOf("Doosron ki lifestyle","Apne halaat aur zarooriyat","Sirf social media"),1),
 Lesson("2. Daulat aur dikhawa aik cheez nahi","Mehangi gaari ya phone dekh kar kisi ki asal daulat ka andaza nahi hota. Jo paisa kharch ho chuka, woh ab aap ke paas nahi. Asal maali mazbooti bachat, kam qarz aur mustaqbil ke liye mojood assets se banti hai. Dikhaway ke bajaye apni financial sehat par tawajjo dein.","Asal daulat kis cheez se mazboot hoti hai?",listOf("Mehngi cheezon se","Bachat aur assets se","Logon ki tareef se"),1),
 Lesson("3. Kismat aur risk dono haqeeqat hain","Har kamyabi sirf hunar ka nateeja nahi aur har nakaami sirf ghalti nahi hoti. Kismat aur risk dono ka asar hota hai. Is liye ek natije ko dekh kar apne aap ko genius ya nakaam na samjhein. Faislay ka tareeqa behtar banayein aur nuqsan bardasht karne ki gunjaish rakhein.","Risk ko kam karne ka behtar tareeqa kya hai?",listOf("Sara paisa aik jagah lagana","Nuqsan ki gunjaish rakhna","Bina soche faisla karna"),1),
 Lesson("4. Bas aur zyada ki bhook se bachain","Agar insaan har waqt doosron se zyada chahe to kabhi mutmain nahi hota. Pehle tay karein ke aap ke liye kitna kafi hai. Apni zarooriyat, family aur mustaqbil ke goals likhein. Aisi cheez ke liye apni aman aur izzat risk par na lagayein jo aap ko waqai zaroori nahi.","Financial sukoon ke liye kya zaroori hai?",listOf("Har haal mein zyada kamana","Apna 'kafi' tay karna","Doosron se muqabla"),1),
 Lesson("5. Choti bachat, lamba waqt","Bachat ki aadat choti raqam se bhi shuru ho sakti hai. Aamdani milte hi pehle apni mumkin bachat alag karein, phir baqi paisay ka budget banayein. Musalsal bachat waqt ke saath emergency aur mustaqbil ke goals mein madad deti hai. Raqam se zyada aadat aham hai.","Bachat kab alag karni behtar hai?",listOf("Mahine ke aakhir mein jo bachay","Aamdani milte hi","Sirf bonus par"),1),
 Lesson("6. Daulat banana aur bachana","Paisa kamana aik skill hai aur usay mehfooz rakhna doosri. Budget, emergency fund, qarz par nazar aur soch samajh kar investment daulat ko bachane mein madad dete hain. Har investment mein risk hota hai; kisi bhi scheme ke guaranteed munafay ke daaway ko baghair jaanch qabool na karein.","Investment se pehle kya karna chahiye?",listOf("Risk samajhna","Sirf munafa dekhna","Qarz le kar foran lagana"),0),
 Lesson("7. Waqt aur sabr ka faida","Bachat aur investment ke natayij aksar waqt ke saath nazar aate hain. Jaldi ameer banne ke waaday aksar khatray chhupate hain. Apna plan haqeeqat pasandana rakhein, fees aur risk samjhein, aur rozana market ki har tabdeeli par ghabra kar faisla na karein.","Lambi muddat ke plan mein kis cheez ki zaroorat hoti hai?",listOf("Sabr aur pabandi","Har roz strategy badalna","Guaranteed profit ka wada"),0),
 Lesson("8. Apni zindagi par control bhi daulat hai","Maali tor par behtar hona sirf bari income ka naam nahi. Agar aap ke paas emergency savings hain aur aap apne waqt ke faislay kar sakte hain to yeh bhi daulat hai. Apne goals ko paisay se jorein: qarz kam karna, taleem, sehat, family aur zaroori aaram.","Financial freedom ka aik faida kya hai?",listOf("Har cheez khareedna","Waqt aur faislon par zyada control","Kabhi budget na banana"),1),
 Lesson("9. Nuqsan se seekhein, badla na lein","Ghalat financial faisla ho jaye to nuqsan poora karne ke liye jaldbazi mein aur bara risk na lein. Pehle ruk kar wajah samjhein. Kya maloomat kam thi? Kya budget se bahar gaye? Seekh likhein aur agla qadam chhota aur socha samjha rakhein.","Nuqsan ke baad behtar rawayya kya hai?",listOf("Badla lene ke liye double risk","Ruk kar wajah samajhna","Nuqsan chhupana"),1),
 Lesson("10. Apna nizaam khud banayein","Aik sada nizaam banayein: mahana budget, qarz ki list, emergency fund ka goal aur bachat ka din. Har mahine 15 minute nizaam check karein. Aamdani ya halaat badlein to budget bhi badlein. Aisa plan banayein jo mushkil dinon mein bhi chal sake.","Acha financial nizaam kaisa hota hai?",listOf("Sada aur pabandi se follow ho","Sirf doosron ki naqal ho","Kabhi check na kiya jaye"),0)
)

class MainActivity : ComponentActivity() {
 private var tts: TextToSpeech? = null
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  tts = TextToSpeech(this) { status ->
   if (status == TextToSpeech.SUCCESS) {
    val result = tts?.setLanguage(Locale("ur","PK"))
    if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) tts?.setLanguage(Locale("ur"))
   }
  }
  setContent { PaisayApp(onSpeak = { tts?.speak(it,TextToSpeech.QUEUE_FLUSH,null,"lesson") }, onStop = { tts?.stop() }) }
 }
 override fun onDestroy() { tts?.stop(); tts?.shutdown(); super.onDestroy() }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaisayApp(onSpeak:(String)->Unit,onStop:()->Unit) {
 val context = LocalContext.current
 val prefs = remember { context.getSharedPreferences("paisay_progress",0) }
 var dark by remember { mutableStateOf(prefs.getBoolean("dark",false)) }
 var selected by remember { mutableIntStateOf(-1) }
 var completed by remember { mutableStateOf<Set<String>>(prefs.getStringSet("completed", emptySet())?.toSet() ?: emptySet()) }
 var chosen by remember { mutableIntStateOf(-1) }
 var checked by remember { mutableStateOf(false) }
 MaterialTheme(colorScheme = if(dark) darkColorScheme() else lightColorScheme()) {
  Scaffold(topBar = { TopAppBar(title={ Text("Paisay Ki Samajh") }, actions={
   TextButton(onClick={ dark=!dark; prefs.edit().putBoolean("dark",dark).apply() }) { Text(if(dark) "Light" else "Dark") }
  }) }) { padding ->
   Column(Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
    if(selected == -1) {
     Text("Asaan Roman Urdu mein maali taleem",style=MaterialTheme.typography.titleMedium)
     Spacer(Modifier.height(8.dp))
     Text("Yeh app offline chalti hai. Lesson khol kar parhein, Auto Read sunain aur quiz hal karein.")
     Spacer(Modifier.height(12.dp))
     Text("Progress: ${completed.size} / ${lessons.size} lessons complete")
     LinearProgressIndicator(progress={completed.size.toFloat()/lessons.size},modifier=Modifier.fillMaxWidth())
     Spacer(Modifier.height(16.dp))
     lessons.forEachIndexed { index, lesson ->
      Card(Modifier.fillMaxWidth().padding(vertical=5.dp).clickable { selected=index; chosen=-1; checked=false }) {
       Row(Modifier.padding(16.dp)) {
        Text(lesson.title,modifier=Modifier.weight(1f))
        Text(if(completed.contains(index.toString())) "✓" else "›")
       }
      }
     }
     Spacer(Modifier.height(20.dp))
     Text("30 din ka amal plan",style=MaterialTheme.typography.titleMedium)
     Text("Din 1–5: apni aamdani aur kharch likhein. Din 6–10: zaroori aur ghair zaroori kharch alag karein. Din 11–15: qarz ki list banayein. Din 16–20: choti emergency bachat shuru karein. Din 21–25: financial goals likhein. Din 26–30: budget review karein aur aglay mahine ka plan banayein.")
    } else {
     val lesson=lessons[selected]
     TextButton(onClick={onStop();selected=-1}) { Text("← Wapas") }
     Text(lesson.title,style=MaterialTheme.typography.titleLarge)
     Spacer(Modifier.height(12.dp))
     Text(lesson.body,style=MaterialTheme.typography.bodyLarge)
     Spacer(Modifier.height(16.dp))
     Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
      Button(onClick={onSpeak(lesson.title+". "+lesson.body)}) { Text("▶ Auto Read") }
      OutlinedButton(onClick=onStop) { Text("■ Stop") }
     }
     HorizontalDivider(Modifier.padding(vertical=16.dp))
     Text("Chhota quiz",style=MaterialTheme.typography.titleMedium)
     Text(lesson.question)
     lesson.options.forEachIndexed { index, option ->
      Row(Modifier.fillMaxWidth().clickable { chosen=index;checked=false }.padding(vertical=4.dp)) {
       RadioButton(selected=chosen==index,onClick={chosen=index;checked=false})
       Text(option,modifier=Modifier.padding(top=12.dp))
      }
     }
     Button(onClick={checked=true},enabled=chosen>=0) { Text("Jawab check karein") }
     if(checked) {
      if(chosen==lesson.answer) {
       Text("Bilkul sahi! Lesson complete ho gaya.")
       if(!completed.contains(selected.toString())) { completed = completed + selected.toString(); prefs.edit().putStringSet("completed", completed).apply() }
      } else Text("Jawab dobara sochain aur phir koshish karein.")
     }
     Spacer(Modifier.height(16.dp))
     OutlinedButton(onClick={onStop();selected=-1}) { Text("Lessons list par wapas") }
    }
   }
  }
 }
}
