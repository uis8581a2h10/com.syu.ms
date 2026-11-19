package n0;

/* JADX INFO: loaded from: classes2.dex */
public class g extends d4 {
    public Runnable B = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18026a != 1) {
                return;
            }
            y0.f.f18081x0[6] = 1;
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
            int[] iArr = u0.b.w4;
            iArr[5] = 6;
            iArr[7] = 22;
            o0.e.f16771g = 0;
            return;
        }
        u0.b.w4[3] = 6;
        y0.d.r();
        y0.d.x();
        z.k.g("/dev/ttyS0");
        y0.d.f18010a[14] = 2;
        y0.d.f18011b[14] = 2;
        y0.d.f18012c[14] = 3;
    }

    @Override // n0.d4
    public void b3() {
        g.f.l();
        if (g.e.g() == 1) {
            int[] iArr = u0.b.w4;
            iArr[5] = 6;
            iArr[7] = 22;
        } else if (g.e.g() == 2) {
            u0.b.w4[3] = 6;
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "RUL";
        m1.a.f13559d = 7;
        u0.b.a4 = true;
        super.j3();
        y0.g.f18086a.a(this.B, 0);
    }
}
