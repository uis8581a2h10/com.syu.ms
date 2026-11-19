package o1;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class v implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f16984c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<a> f16983b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16985d = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16982a = 5;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o f16986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16987b;

        public a(o oVar, int i2) {
            this.f16986a = oVar;
            this.f16987b = i2;
        }
    }

    public synchronized void a(o oVar, int i2) {
        int iUptimeMillis;
        if (this.f16983b.size() == this.f16982a) {
            return;
        }
        if (oVar == null) {
            return;
        }
        int i3 = 0;
        if (i2 >= 0 || this.f16983b.size() == 0 || this.f16983b.get(0).f16987b >= 0) {
            while (i3 < this.f16983b.size() && i2 >= this.f16983b.get(i3).f16987b) {
                i3++;
            }
            this.f16983b.add(i3, new a(oVar, i2));
            if (i2 < 0) {
                this.f16985d++;
            } else if (i3 <= this.f16985d && (iUptimeMillis = i2 - ((int) (SystemClock.uptimeMillis() - this.f16984c))) >= 0) {
                j.e(l.a(), this);
                this.f16985d++;
                j.b(l.a(), this, iUptimeMillis);
            }
        }
    }

    public synchronized void b() {
        this.f16983b.clear();
        if (this.f16985d != -1) {
            this.f16985d = -1;
            j.e(l.a(), this);
        }
    }

    public synchronized void c(int i2, int i3) {
        if (this.f16983b.size() == 0) {
            if (this.f16985d != -1) {
                this.f16985d = -1;
                j.e(l.a(), this);
            }
            return;
        }
        if (this.f16983b.size() == 1) {
            if (i3 == 0) {
                this.f16983b.get(0).f16986a.a(0, null, null, null, null);
            }
        } else if (i3 == 0) {
            if (this.f16985d != -1) {
                this.f16985d = -1;
                j.e(l.a(), this);
            }
            this.f16984c = SystemClock.uptimeMillis();
            this.f16985d = 0;
            if (this.f16983b.get(0).f16987b < 0) {
                this.f16985d = 1;
            }
            j.b(l.a(), this, this.f16983b.get(this.f16985d).f16987b);
        } else {
            if (this.f16985d != -1) {
                this.f16985d = -1;
                j.e(l.a(), this);
            }
            int i4 = this.f16983b.get(0).f16987b;
            if (i4 < 0 && SystemClock.uptimeMillis() - this.f16984c < (-i4)) {
                this.f16983b.get(0).f16986a.a(0, null, null, null, null);
            }
        }
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        o oVar = null;
        int i2 = this.f16985d;
        if (i2 >= 0 && i2 < this.f16983b.size()) {
            oVar = this.f16983b.get(this.f16985d).f16986a;
        }
        o oVar2 = oVar;
        if (oVar2 == null || oVar2.a(0, null, null, null, null)) {
            this.f16985d = -1;
        } else {
            int i3 = this.f16985d + 1;
            this.f16985d = i3;
            if (i3 < this.f16983b.size()) {
                int i4 = this.f16983b.get(this.f16985d).f16987b - this.f16983b.get(this.f16985d - 1).f16987b;
                if (i4 == 0) {
                    run();
                } else {
                    j.b(l.a(), this, i4);
                }
            }
        }
    }
}
