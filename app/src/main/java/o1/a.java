package o1;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static a f16805h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f16806a = Float.MIN_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f16807b = Float.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16808c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f16809d = Float.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f16810e = Float.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<Float> f16811f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16812g = 10;

    public void a(float f2) {
        Log.e("Gps", " calcBaseValue value: " + f2);
        float f3 = this.f16807b;
        if (f3 == Float.MIN_VALUE) {
            this.f16807b = f2;
        } else if (Math.abs(f3 - f2) > 0.5f) {
            this.f16807b = f2;
            this.f16811f.clear();
        }
        this.f16811f.add(Float.valueOf(f2));
        if (this.f16811f.size() == 10) {
            float fFloatValue = 0.0f;
            Iterator<Float> it = this.f16811f.iterator();
            while (it.hasNext()) {
                fFloatValue += it.next().floatValue();
            }
            float f4 = fFloatValue / 10.0f;
            this.f16807b = f4;
            this.f16806a = f4;
            this.f16809d = f4;
            this.f16811f.clear();
            Log.e("Gps", " calcBaseValue Location mBase: " + this.f16806a + " mAltitude: " + this.f16809d);
        }
    }

    public void b(float f2) {
        Log.e("Gps", " fixAltitude from mcu altitude:" + f2);
        if (this.f16808c) {
            float f3 = this.f16809d;
            if (f3 == Float.MIN_VALUE) {
                return;
            }
            float f4 = this.f16810e;
            if (f4 != Float.MIN_VALUE) {
                this.f16809d = f3 + (f2 - f4);
            }
            this.f16810e = f2;
            e(this.f16809d);
            Log.e("Gps", " fixAltitude Location mBase: " + this.f16806a + " mAltitude: " + this.f16809d + " from mcu altitude:" + f2);
        }
    }

    public float c() {
        Log.e("Gps", " getAltitude Location mBase: " + this.f16806a + " mAltitude: " + this.f16809d);
        return this.f16809d;
    }

    public boolean d() {
        return this.f16808c && this.f16806a != Float.MIN_VALUE;
    }

    public void e(float f2) {
        if (this.f16809d != f2) {
            this.f16809d = f2;
            u0.d.L3(183, f2);
        }
    }
}
