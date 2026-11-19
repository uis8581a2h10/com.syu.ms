package n0;

/* JADX INFO: loaded from: classes2.dex */
public class u2 extends d4 {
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
            iArr[0] = 18;
            y0.f.f18083y0[0] = 20;
            iArr[3] = 6;
            iArr[5] = 4;
            iArr[6] = 4;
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
            return;
        }
        u0.b.w4[3] = 6;
        y0.d.r();
        y0.d.x();
        z.k.g("/dev/ttyS0");
        u0.b.n2 = true;
    }

    @Override // n0.d4
    public void b3() {
        super.b3();
        if (g.e.g() == 1) {
            u0.b.w4[7] = 22;
        } else if (g.e.g() == 2) {
            u0.b.w4[3] = 6;
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "HYUN";
        m1.a.f13559d = 153;
        w0.d.J = false;
        super.j3();
        y0.g.f18086a.a(this.B, 0);
    }
}
