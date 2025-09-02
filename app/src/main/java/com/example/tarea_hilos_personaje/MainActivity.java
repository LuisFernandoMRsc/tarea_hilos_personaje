package com.example.tarea_hilos_personaje;

import android.media.Image;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

private Button btnPechera,btnPantalon,btnBotas;
private ImageView imgPechera,imgPantalones,imgBotas;
private ProgressBar pgbPechera,pgbPantalones,pgbBotas;
private boolean estado1,estado2,estado3;
private Handler handler=new Handler(Looper.getMainLooper());
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnPechera=findViewById(R.id.btnPechera);
        btnPantalon=findViewById(R.id.btnPantalones);
        btnBotas=findViewById(R.id.btnBotas);
        imgPechera=findViewById(R.id.imgPechera);
        imgPantalones=findViewById(R.id.imgPantalones);
        imgBotas=findViewById(R.id.imgBotas);
        pgbPechera=findViewById(R.id.pgbPechera);
        pgbPantalones=findViewById(R.id.pgbPantalones);
        pgbBotas=findViewById(R.id.pgbBotas);
        estado1=true;
        estado2=true;
        estado3=true;

        btnBotas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (estado3) {
                    estado3=false;
                    Thread thread3=new Thread(new Runnable() {
                        @Override
                        public void run() {


                            for (int i = 1; i <=100 ; i++) {
                                int progreso=i;
                                try {
                                    Thread.sleep(100);
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        pgbBotas.setProgress(progreso);

                                    }
                                });

                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    imgBotas.setImageResource(R.drawable.botas);
                                }
                            });
                        }

                    }); thread3.start();
                }
            }
        });
        btnPantalon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (estado2) {
                    estado2=false;
                    Thread thread2=new Thread(new Runnable() {
                        @Override
                        public void run() {


                            for (int i = 1; i <=100 ; i++) {
                                int progreso=i;
                                try {
                                    Thread.sleep(100);
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        pgbPantalones.setProgress(progreso);

                                    }
                                });

                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    imgPantalones.setImageResource(R.drawable.pantalones);
                                }
                            });
                        }

                    }); thread2.start();
                }
            }
        });

        btnPechera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (estado1) {
                    estado1=false;
                    Thread thread=new Thread(new Runnable() {
                        @Override
                        public void run() {


                            for (int i = 1; i <=100 ; i++) {
                                int progreso=i;
                                try {
                                    Thread.sleep(100);
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        pgbPechera.setProgress(progreso);

                                    }
                                });

                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    imgPechera.setImageResource(R.drawable.pechera);
                                }
                            });
                        }

                    }); thread.start();
                }

            }
        });

    }
}