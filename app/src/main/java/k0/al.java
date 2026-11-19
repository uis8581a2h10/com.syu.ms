package k0;

/* JADX INFO: loaded from: classes2.dex */
public class al extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3375c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f3376d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{5, 18}, new int[]{6, 26}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 2}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f3377e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f3378f = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            al alVar = al.this;
            byte b2 = (byte) (alVar.f3377e + 1);
            alVar.f3377e = b2;
            if (b2 > 5) {
                l0.b0.o0(alVar.f3378f);
                al.this.f3377e = (byte) 0;
            }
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
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        this.f3377e = (byte) 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2;
        int[][] iArr2;
        byte b3;
        byte b4 = bArr[i2 + 1];
        if (b4 == -4) {
            if (bArr[i2 + 2] != 18) {
                return;
            }
            int i4 = bArr[i2 + 3] & 255;
            this.f3375c = i4;
            int i5 = 0;
            while (true) {
                iArr = this.f3376d;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = this.f3375c;
                if (i6 == iArr[i5][0]) {
                    if (i6 == 0) {
                        break;
                    }
                    this.f3374b = i5;
                    break;
                }
                i5++;
            }
            if (i4 != 0) {
                if (i5 >= iArr.length || (b2 = this.f3377e) != 0) {
                    return;
                }
                this.f3377e = (byte) (b2 + 1);
                l0.b0.l0(iArr[i5][1], 0);
                l0.b0.a(this.f3378f);
                return;
            }
            int i7 = this.f3374b;
            if (i7 < iArr.length && i7 != 255) {
                l0.b0.l0(iArr[i7][1], 1);
                l0.b0.o0(this.f3378f);
                this.f3377e = (byte) 0;
            }
            this.f3374b = 255;
            return;
        }
        if (b4 == -3) {
            int i8 = bArr[i2 + 2] & 255;
            int i9 = bArr[i2 + 3] & 255;
            int i10 = bArr[i2 + 4] & 255;
            int i11 = bArr[i2 + 5] & 255;
            st.z0(27, i8);
            st.z0(12, (i9 >> 7) & 1);
            st.z0(65, (i9 >> 6) & 1);
            st.z0(16, (i9 >> 5) & 1);
            st.z0(20, (i9 >> 4) & 1);
            st.z0(19, (i9 >> 3) & 1);
            st.z0(13, (i9 >> 2) & 1);
            st.z0(11, (i9 >> 0) & 1);
            st.z0(21, i10 & 255);
            st.z0(56, i11 & 15);
            return;
        }
        if (b4 != 18) {
            return;
        }
        int i12 = bArr[i2 + 2] & 255;
        this.f3375c = i12;
        int i13 = 0;
        while (true) {
            iArr2 = this.f3376d;
            if (i13 >= iArr2.length) {
                break;
            }
            int i14 = this.f3375c;
            if (i14 == iArr2[i13][0]) {
                if (i14 == 0) {
                    break;
                }
                this.f3374b = i13;
                break;
            }
            i13++;
        }
        if (i12 != 0) {
            if (i13 >= iArr2.length || (b3 = this.f3377e) != 0) {
                return;
            }
            this.f3377e = (byte) (b3 + 1);
            l0.b0.l0(iArr2[i13][1], 0);
            l0.b0.a(this.f3378f);
            return;
        }
        int i15 = this.f3374b;
        if (i15 < iArr2.length && i15 != 255) {
            l0.b0.l0(iArr2[i15][1], 1);
            l0.b0.o0(this.f3378f);
            this.f3377e = (byte) 0;
        }
        this.f3374b = 255;
    }

    @Override // k0.nt
    public void W2() {
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 97) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
