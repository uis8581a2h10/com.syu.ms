package n0;

/* JADX INFO: loaded from: classes2.dex */
public class q extends d4 {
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
            iArr[2] = 10;
            iArr[7] = 10;
        }
    }

    @Override // n0.d4
    public void C3() {
        y0.g.f18086a.d(this.B);
        super.C3();
    }

    @Override // n0.d4
    public void P2() {
        if (g.e.e() != 6) {
            z.a.f18168w.a("/dev/snd/sound_spectrogram");
            z.k.c();
            u0.b.w4[7] = 22;
        } else {
            u0.b.w4[3] = 6;
            y0.d.r();
            y0.d.x();
            z.k.g("/dev/ttyS0");
        }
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
        k4.f16509c = "FFD";
        m1.a.f13559d = 23;
        y0.f.N = 10;
        super.j3();
        y0.g.f18086a.a(this.B, 0);
        o1.v vVar = e.c.H;
        vVar.b();
        vVar.a(e.a.h(), -500);
        vVar.a(e.a.k(), 2000);
    }
}
