package n0;

import k0.pt;

/* JADX INFO: loaded from: classes2.dex */
public class r extends d4 {
    public Runnable B = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18026a != 1) {
                return;
            }
            int[] iArr = y0.f.f18081x0;
            iArr[0] = 8;
            iArr[2] = 10;
            if (pt.f9191a == 379) {
                y0.h.g0(5, 16);
            }
        }
    }

    @Override // n0.d4
    public void C3() {
        super.C3();
        y0.g.f18086a.d(this.B);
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
        if (!o1.q0.v()) {
            u0.b.w4[7] = 22;
        } else {
            u0.b.w4[7] = 2;
            y0.b.f17947b[6] = 2;
        }
    }

    @Override // n0.d4
    public void X2() throws Throwable {
        u0.b.S3 = 0;
        super.X2();
    }

    @Override // n0.d4
    public void b3() {
        g.f.l();
        if (g.e.g() == 1) {
            u0.b.w4[7] = 22;
        } else if (g.e.g() == 2) {
            u0.b.w4[3] = 6;
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "ZAT";
        m1.a.f13559d = 24;
        u0.b.S3 = 1;
        u0.b.k4 = 1;
        super.j3();
        y0.g.f18086a.a(this.B, 0);
    }
}
