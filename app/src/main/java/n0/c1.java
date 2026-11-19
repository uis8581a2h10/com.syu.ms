package n0;

/* JADX INFO: loaded from: classes2.dex */
public class c1 extends d4 {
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
        k4.f16509c = "LYU";
        m1.a.f13559d = 85;
        super.j3();
        int[] iArr = u0.b.k3;
        iArr[3] = -1;
        iArr[4] = -1;
        iArr[8] = -1;
        iArr[5] = -1;
        iArr[6] = -1;
        iArr[12] = -1;
        iArr[13] = -1;
    }
}
