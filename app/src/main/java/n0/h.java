package n0;

import android.content.Intent;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class h extends d4 {
    public Runnable B = new a();
    public Runnable C = new b();
    public Runnable D = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 10) {
                Intent intent = new Intent("com.microntek.irkeyDown");
                intent.putExtra("keyCode", 45);
                App.c().sendBroadcast(intent);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 10) {
                Intent intent = new Intent("com.microntek.irkeyDown");
                intent.putExtra("keyCode", 46);
                App.c().sendBroadcast(intent);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18026a != 1) {
                return;
            }
            int[] iArr = y0.f.f18081x0;
            iArr[0] = 10;
            iArr[5] = 3;
            iArr[8] = 3;
            iArr[3] = 3;
            iArr[4] = 3;
            iArr[7] = 3;
            iArr[6] = 3;
            iArr[2] = 3;
            iArr[1] = 3;
        }
    }

    @Override // n0.d4
    public void C3() {
        y0.g.f18086a.d(this.D);
        super.C3();
        z.c.f18178b.d(this.B);
        z.c.f18177a.d(this.C);
    }

    @Override // n0.d4
    public void P2() {
        if (g.e.e() == 6) {
            u0.b.w4[3] = 6;
            y0.d.r();
            y0.d.x();
            z.k.g("/dev/ttyS0");
            return;
        }
        z.a.f18168w.a("/dev/snd/sound_spectrogram");
        z.k.c();
        o0.e.f16780k0 = 1;
        o0.e.f16771g = 1;
        z.k.f("/dev/ttyS0");
        u0.b.w4[3] = 3;
        int[] iArr = y0.b.f17947b;
        iArr[4] = iArr[7];
    }

    @Override // n0.d4
    public void a3() throws Throwable {
        u0.b.g4 = false;
        super.a3();
    }

    @Override // n0.d4
    public void b3() {
        g.f.l();
        if (g.e.g() != 1) {
            if (g.e.g() == 2) {
                u0.b.w4[3] = 6;
                return;
            }
            return;
        }
        u0.b.g4 = false;
        o0.e.f16780k0 = 1;
        o0.e.f16771g = 1;
        z.k.f("/dev/ttyS1");
        u0.b.w4[3] = 3;
        int[] iArr = y0.b.f17947b;
        iArr[4] = iArr[7];
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "KYD";
        u0.b.y3 = 2000;
        m1.a.f13559d = 8;
        for (int i2 = 0; i2 < 48; i2++) {
            y0.f.f18081x0[i2] = 5;
        }
        u0.b.Y3 = true;
        u0.b.d4 = true;
        u0.b.W2 = 86;
        u0.b.X2 = 76;
        h0.c.f2503j0 = 0;
        y0.g.f18086a.a(this.D, 0);
        super.j3();
        z.c.f18178b.a(this.B, 0);
        z.c.f18177a.a(this.C, 0);
    }
}
