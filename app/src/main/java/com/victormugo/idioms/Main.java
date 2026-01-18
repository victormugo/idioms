package com.victormugo.idioms;

import java.util.Locale;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.victormugo.idioms.menuOptions.AboutUs;
import com.victormugo.idioms.menuOptions.Feedback;
import com.victormugo.idioms.menuOptions.Info;
import com.victormugo.idioms.menuOptions.RateApp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.speech.tts.TextToSpeech.OnInitListener;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ShareActionProvider;


public class Main extends Activity implements  OnInitListener {

	private ShareActionProvider mShareActionProvider;
    Intent mShareIntent = new Intent();
    
    private TextToSpeech txts;
	private ImageButton btnSpeak1;
	private ImageButton btnSpeak2;
	private ImageButton btnSpeak3;
	private ImageButton btnSpeak4;
	private ImageButton btnSpeak5;
	private ImageButton btnSpeak6;
	private ImageButton btnSpeak7;
	private ImageButton btnSpeak8;
	private ImageButton btnSpeak9;
	private ImageButton btnSpeak10;
	private ImageButton btnSpeak11;
	private ImageButton btnSpeak12;
	private ImageButton btnSpeak13;
	private ImageButton btnSpeak14;
	private ImageButton btnSpeak15;
	private ImageButton btnSpeak16;
	private ImageButton btnSpeak17;
	private ImageButton btnSpeak18;
	private ImageButton btnSpeak19;
	private ImageButton btnSpeak20;
	private ImageButton btnSpeak21;
	private ImageButton btnSpeak22;
	private ImageButton btnSpeak23;
	private ImageButton btnSpeak24;
	private ImageButton btnSpeak25;
	private ImageButton btnSpeak26;
	private ImageButton btnSpeak27;
	private ImageButton btnSpeak28;
	private ImageButton btnSpeak29;
	private ImageButton btnSpeak30;
	private ImageButton btnSpeak31;
	private ImageButton btnSpeak32;
	private ImageButton btnSpeak33;
	private ImageButton btnSpeak34;
	private ImageButton btnSpeak35;
	private ImageButton btnSpeak36;
	private ImageButton btnSpeak37;
	private ImageButton btnSpeak38;
	private ImageButton btnSpeak39;
	private ImageButton btnSpeak40;
	private ImageButton btnSpeak41;
	private ImageButton btnSpeak42;
	private ImageButton btnSpeak43;
	private ImageButton btnSpeak44;
	private ImageButton btnSpeak45;
	private ImageButton btnSpeak46;
	private ImageButton btnSpeak47;
	private ImageButton btnSpeak48;
	private ImageButton btnSpeak49;
	private ImageButton btnSpeak50;
	private ImageButton btnSpeak51;
	private ImageButton btnSpeak52;
	private ImageButton btnSpeak53;
	private ImageButton btnSpeak54;
	private ImageButton btnSpeak55;
	private ImageButton btnSpeak56;
	private ImageButton btnSpeak57;
	private ImageButton btnSpeak58;
	private ImageButton btnSpeak59;
	private ImageButton btnSpeak60;
	private ImageButton btnSpeak61;
	private ImageButton btnSpeak62;
	private ImageButton btnSpeak63;
	private ImageButton btnSpeak64;
	private ImageButton btnSpeak65;
	private ImageButton btnSpeak66;
	private ImageButton btnSpeak67;
	private ImageButton btnSpeak68;
	private ImageButton btnSpeak69;
	private ImageButton btnSpeak70;
	
	private static final int MY_DATA_CHECK_CODE = 1234;
	private AdView mAdView;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        
        mAdView = (AdView) findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);
        
        mShareIntent.setAction(Intent.ACTION_SEND);
		mShareIntent.setType("text/plain");
		mShareIntent.putExtra(Intent.EXTRA_SUBJECT, "Idioms English Spanish List");
		mShareIntent.putExtra(Intent.EXTRA_TEXT, "Hola, he pensado que te podría interesar esta App para aprender inglés: ");
      		
		btnSpeak1 = (ImageButton) findViewById(R.id.audioI1);
		btnSpeak2 = (ImageButton) findViewById(R.id.audioI2);
		btnSpeak3 = (ImageButton) findViewById(R.id.audioI3);
		btnSpeak4 = (ImageButton) findViewById(R.id.audioI4);
		btnSpeak5 = (ImageButton) findViewById(R.id.audioI5);
		btnSpeak6 = (ImageButton) findViewById(R.id.audioI6);
		btnSpeak7 = (ImageButton) findViewById(R.id.audioI7);
		btnSpeak8 = (ImageButton) findViewById(R.id.audioI8);
		btnSpeak9 = (ImageButton) findViewById(R.id.audioI9);
		btnSpeak10 = (ImageButton) findViewById(R.id.audioI10);
		btnSpeak11 = (ImageButton) findViewById(R.id.audioI11);
		btnSpeak12 = (ImageButton) findViewById(R.id.audioI12);
		btnSpeak13 = (ImageButton) findViewById(R.id.audioI13);
		btnSpeak14 = (ImageButton) findViewById(R.id.audioI14);
		btnSpeak15 = (ImageButton) findViewById(R.id.audioI15);
		btnSpeak16 = (ImageButton) findViewById(R.id.audioI16);
		btnSpeak17 = (ImageButton) findViewById(R.id.audioI17);
		btnSpeak18 = (ImageButton) findViewById(R.id.audioI18);
		btnSpeak19 = (ImageButton) findViewById(R.id.audioI19);
		btnSpeak20 = (ImageButton) findViewById(R.id.audioI20);
		btnSpeak21 = (ImageButton) findViewById(R.id.audioI21);
		btnSpeak22 = (ImageButton) findViewById(R.id.audioI22);
		btnSpeak23 = (ImageButton) findViewById(R.id.audioI23);
		btnSpeak24 = (ImageButton) findViewById(R.id.audioI24);
		btnSpeak25 = (ImageButton) findViewById(R.id.audioI25);
		btnSpeak26 = (ImageButton) findViewById(R.id.audioI26);
		btnSpeak27 = (ImageButton) findViewById(R.id.audioI27);
		btnSpeak28 = (ImageButton) findViewById(R.id.audioI28);
		btnSpeak29 = (ImageButton) findViewById(R.id.audioI29);
		btnSpeak30 = (ImageButton) findViewById(R.id.audioI30);
		btnSpeak31 = (ImageButton) findViewById(R.id.audioI31);
		btnSpeak32 = (ImageButton) findViewById(R.id.audioI32);
		btnSpeak33 = (ImageButton) findViewById(R.id.audioI33);
		btnSpeak34 = (ImageButton) findViewById(R.id.audioI34);
		btnSpeak35 = (ImageButton) findViewById(R.id.audioI35);
		btnSpeak36 = (ImageButton) findViewById(R.id.audioI36);
		btnSpeak37 = (ImageButton) findViewById(R.id.audioI37);
		btnSpeak38 = (ImageButton) findViewById(R.id.audioI38);
		btnSpeak39 = (ImageButton) findViewById(R.id.audioI39);
		btnSpeak40 = (ImageButton) findViewById(R.id.audioI40);
		btnSpeak41 = (ImageButton) findViewById(R.id.audioI41);
		btnSpeak42 = (ImageButton) findViewById(R.id.audioI42);
		btnSpeak43 = (ImageButton) findViewById(R.id.audioI43);
		btnSpeak44 = (ImageButton) findViewById(R.id.audioI44);
		btnSpeak45 = (ImageButton) findViewById(R.id.audioI45);
		btnSpeak46 = (ImageButton) findViewById(R.id.audioI46);
		btnSpeak47 = (ImageButton) findViewById(R.id.audioI47);
		btnSpeak48 = (ImageButton) findViewById(R.id.audioI48);
		btnSpeak49 = (ImageButton) findViewById(R.id.audioI49);
		btnSpeak50 = (ImageButton) findViewById(R.id.audioI50);
		btnSpeak51 = (ImageButton) findViewById(R.id.audioI51);
		btnSpeak52 = (ImageButton) findViewById(R.id.audioI52);
		btnSpeak53 = (ImageButton) findViewById(R.id.audioI53);
		btnSpeak54 = (ImageButton) findViewById(R.id.audioI54);
		btnSpeak55 = (ImageButton) findViewById(R.id.audioI55);
		btnSpeak56 = (ImageButton) findViewById(R.id.audioI56);
		btnSpeak57 = (ImageButton) findViewById(R.id.audioI57);
		btnSpeak58 = (ImageButton) findViewById(R.id.audioI58);
		btnSpeak59 = (ImageButton) findViewById(R.id.audioI59);
		btnSpeak60 = (ImageButton) findViewById(R.id.audioI60);
		btnSpeak61 = (ImageButton) findViewById(R.id.audioI61);
		btnSpeak62 = (ImageButton) findViewById(R.id.audioI62);
		btnSpeak63 = (ImageButton) findViewById(R.id.audioI63);
		btnSpeak64 = (ImageButton) findViewById(R.id.audioI64);
		btnSpeak65 = (ImageButton) findViewById(R.id.audioI65);
		btnSpeak66 = (ImageButton) findViewById(R.id.audioI66);
		btnSpeak67 = (ImageButton) findViewById(R.id.audioI67);
		btnSpeak68 = (ImageButton) findViewById(R.id.audioI68);
		btnSpeak69 = (ImageButton) findViewById(R.id.audioI69);
		btnSpeak70 = (ImageButton) findViewById(R.id.audioI70);
		
		// button on click event
        btnSpeak1.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I1en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak2.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I2en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak3.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I3en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak4.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I4en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak5.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I5en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak6.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I6en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak7.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I7en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak8.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I8en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak9.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I9en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak10.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I10en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak11.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I11en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak12.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I12en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak13.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I13en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak14.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I14en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak15.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I15en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak16.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I16en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak17.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I17en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak18.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I18en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak19.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I19en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak20.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I20en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak21.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I21en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak22.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I22en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak23.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I23en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak24.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I24en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak25.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I25en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak26.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I26en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak27.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I27en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak28.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I28en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak29.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I29en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak30.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I30en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak31.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I31en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak32.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I32en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak33.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I33en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak34.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I34en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak35.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I35en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak36.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I36en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak37.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I37en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak38.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I38en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak39.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I39en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak40.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I40en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak41.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I41en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak42.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I42en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak43.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I43en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak44.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I44en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak45.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I45en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak46.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I46en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak47.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I47en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak48.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I48en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak49.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I49en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak50.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I50en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak51.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I51en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak52.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I52en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak53.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I53en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak54.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I54en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak55.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I55en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak56.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I56en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak57.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I57en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak58.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I58en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak59.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I59en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak60.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I60en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak61.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I61en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak62.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I62en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak63.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I63en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak64.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I64en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak65.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I65en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak66.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I66en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak67.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I67en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak68.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I68en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak69.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I69en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        // button on click event
        btnSpeak70.setOnClickListener(new View.OnClickListener() {
 
            @Override
            public void onClick(View arg0) {
    	        txts.setLanguage(Locale.US);
    	        txts.speak(getResources().getString(R.string.I70en), TextToSpeech.QUEUE_FLUSH, null);
            }
 
        });
        
        
        // Fire off an intent to check if a TTS engine is installed
        Intent checkIntent = new Intent();
        checkIntent.setAction(TextToSpeech.Engine.ACTION_CHECK_TTS_DATA);
        startActivityForResult(checkIntent, MY_DATA_CHECK_CODE);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        
        // Find the MenuItem that we know has the ShareActionProvider
	    MenuItem item = menu.findItem(R.id.menu_item_share);
	    
        // Get its ShareActionProvider
	    mShareActionProvider = (ShareActionProvider) item.getActionProvider();

	    // Connect the dots: give the ShareActionProvider its Share Intent
	    if (mShareActionProvider != null) {
	        mShareActionProvider.setShareIntent(mShareIntent);
	    }
	    
	    return super.onCreateOptionsMenu( menu );
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
    	if(item.getTitle().equals("About Us")) {
     	   Intent aboutUs = new Intent(this, AboutUs.class);
     	   this.startActivity(aboutUs);
        }
        else if (item.getTitle().equals("Feedback")){
     	   Intent feedBack = new Intent(this, Feedback.class);
     	   this.startActivity(feedBack);
        
        } else if (item.getTitle().equals("Rate App")){
     	   Intent rateApp = new Intent(this, RateApp.class);
     	   this.startActivity(rateApp);
     	   
        } else if (item.getTitle().equals("Information")){
     	   Intent info = new Intent(this, Info.class);
     	   this.startActivity(info);
        }
        
        return super.onOptionsItemSelected(item);
    }
    
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        if (requestCode == MY_DATA_CHECK_CODE)
        {
            if (resultCode == TextToSpeech.Engine.CHECK_VOICE_DATA_PASS)
            {
                // success, create the TTS instance
                txts = new TextToSpeech(this, this);
                txts.setLanguage(Locale.US);
            }
            else
            {
                // missing data, install it
                Intent installIntent = new Intent();
                installIntent.setAction(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA);
                startActivity(installIntent);
            }
        }
    }
	
	/** Called when leaving the activity */
    @Override
    public void onPause() {
        if (mAdView != null) {
            mAdView.pause();
        }
        super.onPause();
    }

    /** Called when returning to the activity */
    @Override
    public void onResume() {
        super.onResume();
        if (mAdView != null) {
            mAdView.resume();
        }
    }
    
	@Override
	public void onDestroy()
	{
		// Don't forget to shutdown!
		if (txts != null)
		{
			txts.stop();
			txts.shutdown();
		}
		 
		if (mAdView != null) {
            mAdView.destroy();
        }
		
		super.onDestroy();
	}
	    
	@Override
	public void onInit(int status) {
		if (status == TextToSpeech.SUCCESS) {
            int result = txts.setLanguage(Locale.US);
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e("TTS", "This Language is not supported");
            } else {
                btnSpeak1.setEnabled(true);
                btnSpeak2.setEnabled(true);
                btnSpeak3.setEnabled(true);
                btnSpeak4.setEnabled(true);
                btnSpeak5.setEnabled(true);
                btnSpeak6.setEnabled(true);
            }
        } else {
            Log.e("TTS", "Initilization Failed!");
        }
	}
}
