package n0;

/* JADX INFO: loaded from: classes2.dex */
public class a0 extends d4 {
    public Runnable B = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18026a != 1) {
                return;
            }
            y0.f.f18081x0[0] = 9;
        }
    }

    @Override // n0.d4
    public void C3() {
        super.C3();
        y0.g.f18086a.d(this.B);
    }

    @Override // n0.d4
    public void P2() {
        if (g.e.e() == 8) {
            u0.b.S2 = 100;
            u0.b.U2 = 100;
        } else {
            u0.b.S2 = 0;
            u0.b.U2 = 0;
        }
        if (g.e.e() != 6) {
            z.a.f18168w.a("/dev/snd/sound_spectrogram");
            z.k.c();
        } else {
            u0.b.w4[3] = 6;
            y0.d.r();
            y0.d.x();
            z.k.g("/dev/ttyS0");
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "XJL";
        m1.a.f13559d = 39;
        u0.b.X2 = 30;
        e.b.f1629b = 1;
        super.j3();
        y0.g.f18086a.a(this.B, 0);
    }
}
