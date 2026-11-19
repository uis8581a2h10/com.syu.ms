package n0;

/* JADX INFO: loaded from: classes2.dex */
public class x0 extends d4 {
    @Override // n0.d4
    public void P2() {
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
        k4.f16509c = "ZRCN";
        m1.a.f13559d = 80;
        super.j3();
    }
}
