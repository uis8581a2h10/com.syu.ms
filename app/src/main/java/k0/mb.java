package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class mb extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7899c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7900d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 12}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7901e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f7902f = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            mb mbVar = mb.this;
            int i2 = mbVar.f7901e + 1;
            mbVar.f7901e = i2;
            if (i2 > 1) {
                z.k.s(227, 144, 2, 41, 0);
                mb.this.f7901e = 0;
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
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        if (pt.a()) {
            l0.b0.a(this.f7902f);
            l0.e0.e(1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 32) {
            if (b2 != 36) {
                if (b2 == 41) {
                    st.i(bArr[i2 + 2], bArr[i2 + 3], false, 1120);
                    return;
                } else {
                    if (b2 != 48) {
                        return;
                    }
                    st.M(new String(bArr, i2 + 2, i3 - 2));
                    return;
                }
            }
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            } else {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            }
            st.z0(4, (b3 >> 5) & 1);
            st.z0(3, (b3 >> 4) & 1);
            st.z0(0, (b3 >> 2) & 1);
            return;
        }
        if (pt.a()) {
            byte b4 = bArr[i2 + 2];
            byte b5 = bArr[i2 + 3];
            this.f7899c = b4 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f7900d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f7899c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f7898b = i4;
                    break;
                }
                i4++;
            }
            if ((b5 & 255) != 0) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                }
            } else if (i4 <= iArr.length) {
                l0.b0.l0(iArr[this.f7898b][1], 1);
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        if (pt.a()) {
            l0.b0.o0(this.f7902f);
            l0.e0.e(0);
        }
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 6) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
