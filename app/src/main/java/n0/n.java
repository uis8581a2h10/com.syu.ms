package n0;

/* JADX INFO: loaded from: classes2.dex */
public class n extends d4 {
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
            iArr[0] = 10;
            iArr[5] = 4;
            iArr[3] = 4;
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
            z.k.k("/dev/ttyS0", 9600, 1);
        } else {
            u0.b.w4[3] = 6;
            y0.d.r();
            y0.d.x();
            z.k.g("/dev/ttyS0");
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "DCE";
        m1.a.f13559d = 20;
        super.j3();
        y0.g.f18086a.a(this.B, 0);
    }
}
