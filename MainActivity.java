package com.slayerskill.app;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {
    int bg=Color.rgb(13,16,25), card=Color.rgb(25,31,45), muted=Color.rgb(155,166,187), accent=Color.rgb(0,220,160);
    LinearLayout root, content, nav;
    String page="Home";
    public void onCreate(Bundle b){super.onCreate(b); getWindow().setStatusBarColor(bg); getWindow().setNavigationBarColor(bg); show("Home");}
    GradientDrawable shape(int color,int radius){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(radius);return d;}
    TextView text(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(null,Typeface.BOLD);return t;}
    LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
    LinearLayout row(){LinearLayout l=new LinearLayout(this);l.setOrientation(0);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
    void pad(View v,int a){v.setPadding(a,a,a,a);}
    void show(String p){
        page=p; root=column();root.setBackgroundColor(bg);setContentView(root);
        LinearLayout header=row();pad(header,20); TextView brand=text("SLAYER SKILL",22,Color.WHITE,true);header.addView(brand,new LinearLayout.LayoutParams(0,-2,1));header.addView(text("● LIVE",12,accent,true));root.addView(header);
        ScrollView scroll=new ScrollView(this);content=column();pad(content,18);scroll.addView(content);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        if(p.equals("Home")) home(); else if(p.equals("Matches")) matches(); else if(p.equals("Wallet")) wallet(); else profile();
        nav=row();nav.setBackgroundColor(card);
        String[] tabs={"Home","Matches","Wallet","Profile"};for(String tab:tabs){TextView t=text(tab,13,page.equals(tab)?accent:muted,true);t.setGravity(Gravity.CENTER);t.setPadding(0,18,0,18);nav.addView(t,new LinearLayout.LayoutParams(0,-2,1));t.setOnClickListener(v->show(tab));}root.addView(nav);
    }
    void heading(String s){TextView t=text(s,24,Color.WHITE,true);t.setPadding(0,16,0,14);content.addView(t);}
    void tile(String title,String sub,String action){LinearLayout box=column();box.setBackground(shape(card,22));pad(box,18);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=14;content.addView(box,lp);box.addView(text(title,18,Color.WHITE,true));TextView st=text(sub,13,muted,false);st.setPadding(0,8,0,12);box.addView(st);TextView btn=text(action+"  →",14,accent,true);box.addView(btn);btn.setOnClickListener(v->new AlertDialog.Builder(this).setTitle(title).setMessage("This is a demo screen. Tournament services are not connected yet.").setPositiveButton("OK",null).show());}
    void home(){heading("Welcome, Player 👋");tile("Your gaming arena","Join tournaments, compete and climb the leaderboard.","EXPLORE MATCHES");heading("Featured tournament");tile("Battle Royale • Solo","Entry: Free     Prize pool: ₹1,000\nStarts soon • 100 slots","VIEW DETAILS");tile("Squad Showdown","Entry: Free     Prize pool: ₹2,500\n4-player teams","VIEW DETAILS");}
    void matches(){heading("Tournaments");tile("Battle Royale • Solo","Free entry  •  Prize pool ₹1,000  •  100 slots","JOIN TOURNAMENT");tile("Squad Showdown","Free entry  •  Prize pool ₹2,500  •  4-player teams","JOIN TOURNAMENT");tile("Daily Practice Room","Friendly match  •  No entry fee","JOIN MATCH");}
    void wallet(){heading("My Wallet");tile("Available balance","₹0.00\nDemo wallet — no real money is stored.","TRANSACTION HISTORY");tile("Add funds","Payment gateway is not connected in this demo.","ADD MONEY");tile("Withdraw","Withdrawals are not enabled.","WITHDRAW");}
    void profile(){heading("Player Profile");tile("Guest Player","Sign in feature will be connected in a future version.","LOGIN / REGISTER");tile("My matches","Your joined tournaments will appear here.","VIEW MATCHES");tile("Support","Contact support feature is not connected yet.","GET HELP");}
}
