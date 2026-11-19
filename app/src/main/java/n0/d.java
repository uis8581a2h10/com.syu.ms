package n0;

/* JADX INFO: loaded from: classes2.dex */
public class d extends d4 {
    public Runnable B = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18026a != 1) {
                return;
            }
            if (g.e.a() != 4) {
                y0.f.f18081x0[0] = 8;
                return;
            }
            int[] iArr = y0.f.f18081x0;
            iArr[0] = 12;
            iArr[5] = 1;
            iArr[6] = 3;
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
        super.b3();
        if (g.e.g() == 1) {
            u0.b.w4[7] = 22;
        } else if (g.e.g() == 2) {
            u0.b.w4[3] = 6;
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "YG";
        m1.a.f13559d = 4;
        u0.b.g4 = false;
        e.b.f1629b = 1;
        for (int i2 = 0; i2 < 48; i2++) {
            y0.f.f18081x0[i2] = 5;
        }
        u0.b.W2 = 95;
        u0.b.X2 = 76;
        super.j3();
        y0.g.f18086a.a(this.B, 0);
    }
}
