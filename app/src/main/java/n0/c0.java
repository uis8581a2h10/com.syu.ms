package n0;

/* JADX INFO: loaded from: classes2.dex */
public class c0 extends d4 {
    public Runnable B = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = y0.f.f18026a;
        }
    }

    @Override // n0.d4
    public void C3() {
        super.C3();
        y0.g.f18086a.d(this.B);
    }

    @Override // n0.d4
    public void P2() {
        if (g.e.e() != 6) {
            z.a.f18168w.a("/dev/snd/sound_spectrogram");
            z.k.c();
            z.k.k("/dev/ttyS0", 19200, 2);
        } else {
            u0.b.w4[3] = 6;
            y0.d.r();
            y0.d.x();
            z.k.g("/dev/ttyS0");
            u0.a.f17288h[14] = 21;
            y0.d.f18012c[14] = 2;
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "KNS";
        m1.a.f13559d = 41;
        p0.b.f17020g = 5;
        super.j3();
        y0.g.f18086a.a(this.B, 0);
    }
}
