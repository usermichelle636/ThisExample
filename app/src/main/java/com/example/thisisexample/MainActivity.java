package com.example.thisisexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.widget.Toolbar;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

import com.example.thisisexample.R;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    Toolbar toolbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

       vincular();
       setToolbar();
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
        menu.findItem(R.id.nav_logout).setVisible(false);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

        int id = menuItem.getItemId();
        if (id == R.id.nav_inicio) {
            // Acción
        } else if (id == R.id.nav_login) {
            Intent intent = new Intent(MainActivity.this, Login.class);
            startActivity(intent);
        } else if (id == R.id.nav_share) {
            Toast.makeText(this, R.string.share, Toast.LENGTH_SHORT).show();
        } else if (id==R.id.nav_register) {
            Intent intent2 = new Intent(MainActivity.this, Register.class);
            startActivity(intent2);
        }
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
}