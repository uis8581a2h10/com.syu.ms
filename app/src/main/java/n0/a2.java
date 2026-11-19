package n0;

/* JADX INFO: loaded from: classes2.dex */
public class a2 extends d4 {
    public int B = 0;

    @Override // n0.d4
    public void P2() {
        if (g.e.e() == 6) {
            u0.b.w4[3] = 6;
            y0.d.r();
            y0.d.x();
            z.k.g("/dev/ttyS0");
        } else {
            z.a.f18168w.a("/dev/snd/sound_spectrogram");
            z.k.c();
            if (g.e.e() == 7) {
                y0.b.r();
            }
        }
        if (o1.q0.v()) {
            h0.c.f2507l0 = true;
        }
    }

    @Override // n0.d4
    public void b3() {
        g.f.l();
        if (g.e.g() == 1) {
            u0.b.w4[5] = 20;
            u0.b.x4[5] = 3;
        } else if (g.e.g() == 2) {
            u0.b.w4[3] = 6;
            y0.d.f18010a[14] = 2;
            y0.d.f18011b[14] = 9;
            y0.d.f18012c[14] = 3;
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "GYOU";
        m1.a.f13559d = 121;
        super.j3();
        if (o1.q0.v()) {
            u0.b.S2 = 50;
            u0.b.U2 = 50;
        }
    }
}
