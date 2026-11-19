package k0;

/* JADX INFO: loaded from: classes2.dex */
public class gj extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5726c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5727d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f5728e = {new int[]{1, 0}, new int[]{4, 55}, new int[]{6, 6}, new int[]{9, 12}, new int[]{16, 16}, new int[]{21, 34}, new int[]{22, 35}, new int[]{25, 3}, new int[]{26, 4}, new int[]{32, 1}, new int[]{36, 54}, new int[]{42, 29}, new int[]{43, 5}, new int[]{48, 18}, new int[]{51, 24}, new int[]{52, 18}, new int[]{53, 26}, new int[]{57, 25}, new int[]{59, 2}, new int[]{66, 38}, new int[]{75, 21}, new int[]{95, 13}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5729f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5730g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f5731h = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            gj gjVar = gj.this;
            gjVar.f5729f = 0;
            gjVar.f5730g = 0;
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(this.f5731h, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        byte b2 = bArr[i2 + 1];
        if (b2 == 33) {
            this.f5726c = bArr[i2 + 2] & 255;
            byte b3 = bArr[i2 + 3];
            int i5 = 0;
            while (true) {
                iArr = this.f5728e;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = this.f5726c;
                if (i6 == iArr[i5][0]) {
                    if (i6 == 0) {
                        break;
                    }
                    this.f5725b = i5;
                    break;
                }
                i5++;
            }
            if ((b3 & 255) != 0 && this.f5727d == 0) {
                if (i5 < iArr.length) {
                    l0.b0.l0(iArr[i5][1], 0);
                    this.f5727d = 1;
                    return;
                }
                return;
            }
            int i7 = this.f5725b;
            if (i7 < iArr.length && i7 != 255) {
                l0.b0.l0(iArr[i7][1], 1);
            }
            this.f5725b = 255;
            this.f5727d = 0;
            return;
        }
        if (b2 != 34) {
            return;
        }
        byte b4 = bArr[i2 + 2];
        byte b5 = bArr[i2 + 3];
        if (b4 != 1) {
            if (b4 == 2 && b5 != (i4 = this.f5730g)) {
                if (b5 > i4) {
                    for (int i8 = 0; i8 < b5 - this.f5730g; i8++) {
                        l0.b0.l0(31, 0);
                        l0.b0.l0(31, 1);
                    }
                } else if (b5 < i4) {
                    for (int i9 = 0; i9 < this.f5730g - b5; i9++) {
                        l0.b0.l0(30, 0);
                        l0.b0.l0(30, 1);
                    }
                }
                this.f5730g = b5;
                return;
            }
            return;
        }
        int i10 = this.f5729f;
        if (b5 != i10) {
            if (b5 > i10) {
                for (int i11 = 0; i11 < b5 - this.f5729f; i11++) {
                    l0.b0.l0(7, 0);
                    l0.b0.l0(7, 1);
                }
            } else if (b5 < i10) {
                for (int i12 = 0; i12 < this.f5729f - b5; i12++) {
                    l0.b0.l0(8, 0);
                    l0.b0.l0(8, 1);
                }
            }
            this.f5729f = b5;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f5731h);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
