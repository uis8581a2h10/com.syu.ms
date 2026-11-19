package k0;

/* JADX INFO: loaded from: classes2.dex */
public class x5 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12020c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12021d = {new int[]{6, 2}, new int[]{13, 18}, new int[]{25, 67}, new int[]{26, 68}, new int[]{27, 3}, new int[]{28, 4}, new int[]{55, 12}, new int[]{56, 33}, new int[]{57, 32}, new int[]{58, 18}, new int[]{59, 26}, new int[]{66, 27}, new int[]{67, 28}, new int[]{68, 25}, new int[]{69, 53}, new int[]{70, 21}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12022e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f12023f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f12024g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x5 x5Var = x5.this;
            int i2 = x5Var.f12022e;
            if (i2 != 0) {
                x5Var.f12022e = i2 - 1;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x5.this.V2();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        if (pt.a()) {
            st.z(this.f12023f);
            l0.g.i();
            l0.b0.a(this.f12024g);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        if (bArr[i2 + 1] == -96 && pt.a()) {
            int i4 = i2 + 4;
            if (this.f12020c != (bArr[i4] & 255) || this.f12022e == 0) {
                this.f12020c = bArr[i4] & 255;
                int i5 = 0;
                while (true) {
                    iArr = this.f12021d;
                    if (i5 >= iArr.length) {
                        break;
                    }
                    int i6 = this.f12020c;
                    if (i6 == iArr[i5][0]) {
                        if (i6 == 0) {
                            break;
                        }
                        this.f12019b = i5;
                        break;
                    }
                    i5++;
                }
                if (this.f12020c != 0) {
                    if (i5 < iArr.length) {
                        this.f12022e = 1;
                        l0.b0.l0(iArr[i5][1], 0);
                        l0.b0.l0(this.f12021d[this.f12019b][1], 1);
                        return;
                    }
                    return;
                }
                int i7 = this.f12019b;
                if (i7 < iArr.length && i7 != 255) {
                    l0.b0.l0(iArr[i7][1], 1);
                }
                this.f12019b = 255;
            }
        }
    }

    @Override // k0.nt
    public void V2() {
        if (l0.g.g() >= 6) {
            if (l0.g.h(0) != 170) {
                int i2 = l0.g.f13085c + 1;
                l0.g.f13085c = i2;
                l0.g.f13085c = i2 % l0.g.f13087e;
                return;
            }
            byte b2 = 0;
            byte bH = 0;
            while (b2 < 5) {
                bH = b2 == 0 ? l0.g.h(b2) : (byte) (bH ^ l0.g.h(b2));
                b2 = (byte) (b2 + 1);
            }
            if (bH != l0.g.h(b2)) {
                int i3 = l0.g.f13085c + 1;
                l0.g.f13085c = i3;
                l0.g.f13085c = i3 % l0.g.f13087e;
                return;
            }
            int i4 = 0;
            while (i4 < 4) {
                i4++;
                l0.g.f13089g[i4] = l0.g.h(i4);
            }
            l0.g.f13089g[0] = 2;
            l0.g.f13085c = (l0.g.f13085c + (i4 + 2)) % l0.g.f13087e;
            U2(l0.g.f13089g, 0, i4 + 1);
        }
    }

    @Override // k0.nt
    public void W2() {
        if (pt.a()) {
            st.q0(this.f12023f);
            l0.b0.o0(this.f12024g);
        }
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
