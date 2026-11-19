package x0;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.os.Handler;
import app.App;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class b extends d implements SensorEventListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SensorManager f17872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Handler f17873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinkedList<Float> f17874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Runnable f17878i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f17879j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Runnable f17880k;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Boolean f17881a = null;

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue = this.f17881a.booleanValue();
            boolean z2 = b.this.f17877h;
            if (zBooleanValue != z2) {
                Boolean boolValueOf = Boolean.valueOf(z2);
                this.f17881a = boolValueOf;
                u0.d.d1(boolValueOf.booleanValue() ? 1 : 0);
            }
        }
    }

    /* JADX INFO: renamed from: x0.b$b, reason: collision with other inner class name */
    public class RunnableC0125b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f17883a = false;

        public RunnableC0125b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2 = u0.b.f17301a0 == 1 && u0.b.f17318g == 1;
            if (z2 == this.f17883a) {
                return;
            }
            this.f17883a = z2;
            if (z2) {
                b bVar = b.this;
                bVar.f17873d.postDelayed(bVar.f17880k, 2000L);
                return;
            }
            try {
                b bVar2 = b.this;
                bVar2.f17873d.removeCallbacks(bVar2.f17880k);
                b bVar3 = b.this;
                bVar3.f17872c.unregisterListener(bVar3);
            } catch (Exception unused) {
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f17873d.removeCallbacks(this);
            b.this.l(5);
        }
    }

    public b(int i2) {
        super(i2);
        this.f17872c = null;
        this.f17873d = new Handler();
        this.f17874e = new LinkedList<>();
        this.f17875f = 10;
        this.f17876g = 1000;
        this.f17877h = false;
        this.f17878i = new a();
        this.f17879j = new RunnableC0125b();
        this.f17880k = new c();
        this.f17872c = (SensorManager) App.c().getSystemService(Context.SENSOR_SERVICE);
    }

    @Override // x0.d
    public void b() {
        this.f17874e.clear();
        u0.c.f17381m.d(this.f17879j);
        u0.c.f17373e.d(this.f17879j);
    }

    @Override // x0.d
    public void j() {
        u0.c.f17373e.a(this.f17879j, 0);
        u0.c.f17381m.a(this.f17879j, 1);
    }

    public void l(int... iArr) {
        if (u0.b.f17301a0 == 1 && u0.b.f17318g == 1 && iArr != null) {
            for (int i2 : iArr) {
                this.f17872c.registerListener(this, this.f17872c.getDefaultSensor(i2), 2);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 5) {
            float f2 = sensorEvent.values[0];
            if (g.e.j(61)) {
                this.f17874e.add(Float.valueOf(f2));
                if (this.f17874e.size() == 10) {
                    float fFloatValue = 0.0f;
                    Iterator<Float> it = this.f17874e.iterator();
                    while (it.hasNext()) {
                        fFloatValue += it.next().floatValue();
                    }
                    this.f17877h = fFloatValue <= 10000.0f;
                    this.f17873d.removeCallbacks(this.f17878i);
                    this.f17873d.removeCallbacks(this.f17878i, Integer.valueOf(ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT));
                    this.f17874e.clear();
                }
            }
        }
    }
}
