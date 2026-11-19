package n0;

/* JADX INFO: loaded from: classes2.dex */
public class i1 extends d4 {
    public int B = 0;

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
        if (g.e.e() == 7) {
            y0.b.r();
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "XY";
        m1.a.f13559d = 97;
        u0.b.k2 = true;
        u0.b.s2 = false;
        super.j3();
        if (o1.q0.v()) {
            u0.b.S2 = 50;
            u0.b.U2 = 50;
        }
    }
}
