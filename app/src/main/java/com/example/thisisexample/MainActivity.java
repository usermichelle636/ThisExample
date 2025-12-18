package com.example.thisisexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.widget.Toolbar;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    static final String SUPABASE_URL = "https://qfvgoljvvmwjjzeakjdw.supabase.co/rest/v1/users";
    static final String SUPABASE_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InFmdmdvbGp2dm13amp6ZWFramR3Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3NjQxMjQ4NDgsImV4cCI6MjA3OTcwMDg0OH0.5TqlU2iy3xksrWxpnEzrq_zLSn0z5F_IKx8kw1PjPVM";
    static boolean isLoggedIn=false;
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    Toolbar toolbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

       vincular();
       setToolbar();
        back();
        hide();
        action();
    }
    private void vincular(){
        drawerLayout=findViewById(R.id.main);
        navigationView=findViewById(R.id.nav_view);
        toolbar=findViewById(R.id.toolbar);
    }
    protected void setToolbar(){
        setSupportActionBar(toolbar);
    }
    protected void action(){
        navigationView.bringToFront();
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this,drawerLayout,toolbar,R.string.navigation_drawer_open,R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setCheckedItem(R.id.main);
    }
    public void hide(){
        Menu menu = navigationView.getMenu();
        //boolean isLoggedIn = getIntent().getBooleanExtra("isLoggedIn", false);
        if(MainActivity.isLoggedIn) {
            menu.findItem(R.id.nav_logout).setVisible(true);
            menu.findItem(R.id.nav_user).setVisible(true);
            menu.findItem(R.id.nav_register).setVisible(false);
            menu.findItem(R.id.nav_login).setVisible(false);
        }else{
            menu.findItem(R.id.nav_logout).setVisible(false);
            menu.findItem(R.id.nav_user).setVisible(false);
            menu.findItem(R.id.nav_register).setVisible(true);
            menu.findItem(R.id.nav_login).setVisible(true);
        }
    }
    public void back(){
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {

                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    onBackPressed();
                }
            }
        });
        }
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

        int id = menuItem.getItemId();
        if (id == R.id.nav_inicio) {
            Intent intent5 = new Intent(MainActivity.this, MainActivity.class);
            startActivity(intent5);
        }else if (id==R.id.nav_transparencia) {
            Intent intent0 = new Intent(MainActivity.this, Transparencia.class);
            startActivity(intent0);
        }/*else if (id==R.id.nav_servicio) {
            Intent intent1 = new Intent(MainActivity.this, Servicios.class);
            startActivity(intent1);
        }else if (id==R.id.nav_denuncia) {
            Intent intent2 = new Intent(MainActivity.this, Denuncia.class);
            startActivity(intent2);
        }*/else if (id==R.id.nav_register) {
            Intent intent3 = new Intent(MainActivity.this, Register.class);
            startActivity(intent3);
        }else if (id == R.id.nav_login) {
            Intent intent4 = new Intent(MainActivity.this, Login.class);
            startActivity(intent4);
        }else if (id == R.id.nav_share) {
            Toast.makeText(this, R.string.share, Toast.LENGTH_SHORT).show();
        }else if (id == R.id.nav_user) {
            Intent intent6= new Intent(MainActivity.this, User.class);
            startActivity(intent6);

        }
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
}
