package n0;

import android.provider.Settings;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class f extends d4 {
    public int B = -1;
    public int C = -1;
    public Runnable D = new a();
    public Runnable E = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            if (fVar.B == y0.f.Q0 && fVar.C == u0.b.m4) {
                return;
            }
            int i2 = y0.f.Q0;
            fVar.B = i2;
            int i3 = u0.b.m4;
            fVar.C = i3;
            if (h0.c.G == 0) {
                if (i2 == 1 || i3 == 1) {
                    z.k.s(1, 0, 178);
                } else {
                    z.k.s(1, 0, 177);
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = y0.f.f18026a;
            if (i2 != 1) {
                if (i2 == 2) {
                    int[] iArr = y0.f.f18081x0;
                    iArr[5] = 6;
                    iArr[7] = 10;
                    iArr[2] = 5;
                    iArr[3] = 8;
                    iArr[6] = 2;
                    iArr[0] = 7;
                    return;
                }
                if (i2 != 5) {
                    return;
                }
            }
            int[] iArr2 = y0.f.f18081x0;
            iArr2[0] = 8;
            iArr2[5] = 3;
            iArr2[4] = 10;
            iArr2[6] = 4;
        }
    }

    @Override // n0.d4
    public void C3() {
        super.C3();
        y0.g.f18086a.d(this.E);
        y0.g.f18105t.d(this.D);
        u0.c.G.d(this.D);
    }

    @Override // n0.d4
    public void P2() {
        if (g.e.e() == 6) {
            int[] iArr = u0.b.w4;
            iArr[3] = 6;
            y0.d.r();
            y0.d.x();
            z.k.g("/dev/ttyS0");
            iArr[5] = 22;
            y0.d.f18010a[14] = 2;
            y0.d.f18011b[14] = 2;
            y0.d.f18012c[14] = 3;
            return;
        }
        z.a.f18168w.a("/dev/snd/sound_spectrogram");
        z.k.c();
        if (o1.q0.v()) {
            int[] iArr2 = u0.b.w4;
            iArr2[7] = 6;
            iArr2[5] = 20;
        } else {
            int[] iArr3 = u0.b.w4;
            iArr3[7] = 22;
            iArr3[5] = 22;
        }
        if (k4.f16507a == 3) {
            z.k.l("/dev/ttyS0");
            int[] iArr4 = u0.b.w4;
            iArr4[7] = 6;
            iArr4[5] = 20;
            y0.b.f17947b[6] = 10;
            return;
        }
        o0.e.f16780k0 = 1;
        o0.g.y(5);
        u0.b.w4[3] = 6;
        int[] iArr5 = y0.b.f17947b;
        iArr5[4] = iArr5[7];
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
        if (o1.q0.v()) {
            int[] iArr = u0.b.w4;
            iArr[7] = 6;
            iArr[5] = 20;
        } else {
            int[] iArr2 = u0.b.w4;
            iArr2[7] = 22;
            iArr2[5] = 22;
        }
        if (k4.f16507a == 3) {
            z.k.l("/dev/ttyS1");
            int[] iArr3 = u0.b.w4;
            iArr3[7] = 6;
            iArr3[5] = 22;
            y0.b.f17947b[6] = 3;
            if (g.e.e() == 18 || g.e.e() == 31) {
                int[] iArr4 = u0.b.x4;
                iArr4[7] = 4;
                iArr4[5] = 3;
            }
        } else {
            o0.e.f16780k0 = 1;
            o0.g.y(5);
            u0.b.w4[3] = 22;
            int[] iArr5 = y0.b.f17947b;
            iArr5[4] = iArr5[7];
        }
        if (g.e.e() == 11) {
            u0.b.w4[7] = 24;
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "ZYC";
        m1.a.f13559d = 6;
        p0.b.f17020g = 4;
        h0.c.f2503j0 = 1;
        y0.b.f17954i = 0;
        super.j3();
        y0.g.f18086a.a(this.E, 0);
        int i2 = k4.f16507a;
        if (i2 == 3) {
            Settings.Secure.putInt(App.c().getContentResolver(), "bd_gps_enabled", 0);
            p0.b.f17020g = 3;
            y0.f.N = 20;
        } else if (i2 == 4) {
            Settings.Secure.putInt(App.c().getContentResolver(), "bd_gps_enabled", 0);
        }
        y0.g.f18105t.a(this.D, 1);
        u0.c.G.a(this.D, 1);
    }
}
