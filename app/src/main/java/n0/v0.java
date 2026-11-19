package n0;

/* JADX INFO: loaded from: classes2.dex */
public class v0 extends d4 {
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
        if (o1.q0.v()) {
            u0.b.w4[5] = 20;
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "DDFG";
        m1.a.f13559d = 72;
        super.j3();
    }
}
