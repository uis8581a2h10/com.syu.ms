package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class qq extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9680c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9681d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{19, 3}, new int[]{20, 4}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f9682e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f9683f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f9684g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(qq.this.f9684g);
            qq.this.f9682e = (byte) 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            qq qqVar = qq.this;
            byte b2 = (byte) (qqVar.f9682e - 1);
            qqVar.f9682e = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(qqVar.f9684g);
                qq.this.f9682e = (byte) 5;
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
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 1;
        otVar.f8830g = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 32) {
            if (b2 == 36) {
                int i4 = i2 + 2;
                st.z0(5, (bArr[i4] >> 3) & 1);
                st.z0(4, (bArr[i4] >> 5) & 1);
                st.z0(3, (bArr[i4] >> 4) & 1);
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (bArr[i4] >> 7) & 1);
                    st.z0(2, (bArr[i4] >> 6) & 1);
                    return;
                } else {
                    st.z0(1, (bArr[i4] >> 6) & 1);
                    st.z0(2, (bArr[i4] >> 7) & 1);
                    return;
                }
            }
            if (b2 != 40) {
                if (b2 != 48) {
                    return;
                }
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            int i5 = bArr[i2 + 2] & 255;
            st.z0(10, (i5 >> 7) & 1);
            st.z0(11, (i5 >> 6) & 1);
            st.z0(13, (i5 >> 3) & 1);
            int i6 = bArr[i2 + 3] & 255;
            st.z0(18, (i6 >> 7) & 1);
            st.z0(19, (i6 >> 6) & 1);
            st.z0(20, (i6 >> 5) & 1);
            st.z0(21, i6 & 15);
            st.z0(44, bArr[i2 + 9] & 7);
            return;
        }
        byte b3 = bArr[i2 + 2];
        byte b4 = bArr[i2 + 3];
        this.f9680c = b3 & 255;
        int i7 = 0;
        while (true) {
            iArr = this.f9681d;
            if (i7 >= iArr.length) {
                break;
            }
            int i8 = this.f9680c;
            if (i8 == iArr[i7][0]) {
                if (i8 == 0) {
                    break;
                }
                this.f9679b = i7;
                break;
            }
            i7++;
        }
        int i9 = b4 & 255;
        if (i9 == 1) {
            if (i7 < iArr.length) {
                l0.b0.l0(iArr[i7][1], 0);
            }
        } else if (i9 == 0) {
            int i10 = this.f9679b;
            if (i10 < iArr.length && i10 != 255) {
                l0.b0.l0(iArr[i10][1], 1);
            }
            this.f9679b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f9683f);
        l0.b0.p0(this.f9684g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 98) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 224, 2, iArr[0], iArr[1]);
    }
}
