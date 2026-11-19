package k0;

import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class v3 extends nt implements o1.q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11236c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11237d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 12}, new int[]{7, 2}, new int[]{16, 9}, new int[]{17, 6}, new int[]{18, 54}, new int[]{19, 12}, new int[]{20, 27}, new int[]{21, 28}, new int[]{22, 21}, new int[]{23, 0}, new int[]{24, 1}, new int[]{25, 54}, new int[]{26, 18}, new int[]{27, 55}, new int[]{28, 38}, new int[]{29, 53}, new int[]{30, 7}, new int[]{31, 8}, new int[]{34, 27}, new int[]{35, 28}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f11238e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f11239f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f11240g = new byte[1024];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11241h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11242i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11243j = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v3 v3Var = v3.this;
            byte b2 = (byte) (v3Var.f11238e + 1);
            v3Var.f11238e = b2;
            if (b2 > 5) {
                l0.b0.o0(v3Var.f11239f);
                v3.this.f11238e = (byte) 0;
            }
        }
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8831h = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2;
        byte b3 = bArr[i2];
        if (b3 != 33) {
            if (b3 != 127) {
                return;
            }
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        byte b4 = bArr[i2 + 2];
        byte b5 = bArr[i2 + 3];
        this.f11236c = b4 & 255;
        int i4 = 0;
        while (true) {
            iArr = this.f11237d;
            if (i4 >= iArr.length) {
                break;
            }
            int i5 = this.f11236c;
            if (i5 == iArr[i4][0]) {
                if (i5 == 0) {
                    break;
                }
                this.f11235b = i4;
                break;
            }
            i4++;
        }
        int i6 = this.f11236c;
        if (i6 == 30) {
            for (int i7 = 0; i7 < (b5 & 255); i7++) {
                l0.b0.l0(7, 0);
            }
            l0.b0.l0(7, 1);
            return;
        }
        if (i6 == 31) {
            for (int i8 = 0; i8 < (b5 & 255); i8++) {
                l0.b0.l0(8, 0);
            }
            l0.b0.l0(8, 1);
            return;
        }
        if (i6 == 34) {
            for (int i9 = 0; i9 < (b5 & 255); i9++) {
                l0.b0.l0(27, 0);
            }
            l0.b0.l0(27, 1);
            return;
        }
        if (i6 == 35) {
            for (int i10 = 0; i10 < (b5 & 255); i10++) {
                l0.b0.l0(28, 0);
            }
            l0.b0.l0(28, 1);
            return;
        }
        if ((b5 & 255) != 0) {
            if (i4 >= iArr.length || (b2 = this.f11238e) != 0) {
                return;
            }
            this.f11238e = (byte) (b2 + 1);
            l0.b0.l0(iArr[i4][1], 0);
            l0.b0.a(this.f11239f);
            return;
        }
        int i11 = this.f11235b;
        if (i11 < iArr.length && i11 != 255) {
            l0.b0.l0(iArr[i11][1], 1);
            l0.b0.o0(this.f11239f);
            this.f11238e = (byte) 0;
        }
        this.f11235b = 255;
    }

    @Override // k0.nt
    public void W2() {
    }

    @Override // o1.q
    public void b(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        if (bArr != null) {
            a.f.p().t(LogType.CANBUS, "OBD Rcv--> " + o1.b0.d(bArr, 0, bArr.length));
            int[] iArr = new int[bArr.length];
            int length = bArr.length - 1;
            for (int i5 = 0; i5 < length; i5++) {
                iArr[i5] = bArr[i5] & 255;
            }
            o1.x.B(pt.f9201f, 1052, iArr);
        }
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.f11241h + bArr.length > 1024) {
            this.f11241h = 0;
            this.f11242i = 0;
            this.f11243j = 0;
        }
        System.arraycopy(bArr, 0, this.f11240g, this.f11241h, bArr.length);
        int length2 = this.f11241h + bArr.length;
        this.f11241h = length2;
        int i6 = this.f11243j;
        if (i6 != 0) {
            if (i6 >= length2) {
                return;
            }
            byte b2 = this.f11240g[1];
            int i7 = 2;
            while (true) {
                i4 = this.f11243j;
                if (i7 >= i4) {
                    break;
                }
                b2 = (byte) (b2 + this.f11240g[i7]);
                i7++;
            }
            byte b3 = (byte) (b2 ^ 255);
            byte[] bArr2 = this.f11240g;
            if (b3 == bArr2[i4]) {
                U2(bArr2, 1, bArr2[2] + 2);
                this.f11242i = this.f11243j + 1;
            } else {
                this.f11242i = 2;
            }
            this.f11243j = 0;
        }
        int i8 = this.f11241h - 2;
        while (true) {
            i2 = this.f11242i;
            if (i2 >= i8) {
                break;
            }
            byte[] bArr3 = this.f11240g;
            if (bArr3[i2] == 46) {
                if (this.f11243j > 512) {
                    this.f11243j = 0;
                } else {
                    int i9 = bArr3[i2 + 2] + i2 + 3;
                    this.f11243j = i9;
                    if (i9 >= this.f11241h) {
                        this.f11243j = i9 - i2;
                        break;
                    }
                    byte b4 = bArr3[i2 + 1];
                    int i10 = i2 + 2;
                    while (true) {
                        i3 = this.f11243j;
                        if (i10 >= i3) {
                            break;
                        }
                        b4 = (byte) (b4 + this.f11240g[i10]);
                        i10++;
                    }
                    byte b5 = (byte) (b4 ^ 255);
                    byte[] bArr4 = this.f11240g;
                    if (b5 == bArr4[i3]) {
                        int i11 = this.f11242i;
                        U2(bArr4, i11 + 1, bArr4[i11 + 2] + 2);
                        this.f11242i = this.f11243j;
                    } else {
                        this.f11242i++;
                    }
                    this.f11243j = 0;
                }
            }
            this.f11242i++;
        }
        if (i2 != 0) {
            int i12 = this.f11241h - i2;
            this.f11241h = i12;
            if (i12 != 0) {
                byte[] bArr5 = this.f11240g;
                System.arraycopy(bArr5, i2, bArr5, 0, i12);
            }
            this.f11242i = 0;
        }
    }
}
