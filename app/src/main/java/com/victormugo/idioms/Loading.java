package com.victormugo.idioms;

import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.HitBuilders;
import com.google.android.gms.analytics.Tracker;
import com.victormugo.idioms.analytics.GoogleAnalyticsApp;
import com.victormugo.idioms.analytics.GoogleAnalyticsApp.TrackerName;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.StrictMode;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

public class Loading extends Activity {
	private long	tiempo1 = 1000; 	//0.5 segundos;
	private long	tiempo3 = 1500; //1.5 segundos;
	private ImageView imagen1;
	private ImageView imagen2;
	private ImageView imagen3;
	private ImageView imagen4;
	private ImageView imagen5;
	private ImageView imagen6;
	private TextView web;
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        //Permitir conexiones a WebService para todas las versiones de android.
    	if (android.os.Build.VERSION.SDK_INT >= 11) 
    	{
    		StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
    		StrictMode.setThreadPolicy(policy);
    	}
		
		//Quitar la barra del titulo
	    this.requestWindowFeature(Window.FEATURE_NO_TITLE);
	    this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.loading);
        
        //Google Analytics
        Tracker t = ((GoogleAnalyticsApp) getApplication()).getTracker(TrackerName.APP_TRACKER);
		t.setScreenName("Loading");
		t.send(new HitBuilders.AppViewBuilder().build());
		
        web = (TextView)findViewById(R.id.TextViewCargando);
	    Typeface face = Typeface.createFromAsset(getAssets(),"fonts/ShadowsIntoLight.ttf");
	    web.setTypeface(face);
	    
	    final Animation animTranslate = AnimationUtils.loadAnimation(this,R.anim.anim_translate);
	    
	    imagen1 = (ImageView) findViewById(R.id.imageViewCargando1);
	    imagen2 = (ImageView) findViewById(R.id.imageViewCargando2);
	    imagen3 = (ImageView) findViewById(R.id.imageViewCargando3);
	    imagen4 = (ImageView) findViewById(R.id.imageViewCargando4);
	    imagen5 = (ImageView) findViewById(R.id.imageViewCargando5);
	    imagen6 = (ImageView) findViewById(R.id.imageViewCargando6);
	    
    	new Thread() {
            public void run() {
            	
            	try {
        			Thread.sleep(tiempo3);
        		} catch (InterruptedException e) {
        			// TODO Auto-generated catch block
        			e.printStackTrace();
        		}
            	
            	runOnUiThread(new Runnable() {
            		public void run() {
            			imagen1.startAnimation(animTranslate);
            			imagen2.startAnimation(animTranslate);
            			imagen3.startAnimation(animTranslate);
            			imagen4.startAnimation(animTranslate);
            			imagen5.startAnimation(animTranslate);
            			imagen6.startAnimation(animTranslate);
            		}
    	        });
            	
            	try {
        			Thread.sleep(tiempo1);
        		} catch (InterruptedException e) {
        			// TODO Auto-generated catch block
        			e.printStackTrace();
        		}
            	
            	Intent intent = new Intent(Loading.this, Main.class); //
            	startActivity(intent);
            	finish();
            }
    	}.start();
	}
    
    @Override
	protected void onStart() {
		// TODO Auto-generated method stub
		super.onStart();
		GoogleAnalytics.getInstance(Loading.this).reportActivityStart(this);
	}


	@Override
	protected void onStop() {
		// TODO Auto-generated method stub
		super.onStop();
		GoogleAnalytics.getInstance(Loading.this).reportActivityStop(this);
	}
}
