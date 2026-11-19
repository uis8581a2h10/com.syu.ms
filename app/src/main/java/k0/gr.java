package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class gr extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5783c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f5784d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 12}, new int[]{6, 18}, new int[]{7, 2}, new int[]{8, 26}};

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        switch (iArr[0]) {
            case 33:
                if (iArr[1] == 0) {
                    if (pt.f9203g[10] == 1) {
                        a3(128, 0);
                    }
                } else if (pt.f9203g[10] == 0) {
                    a3(128, 0);
                }
                break;
            case 34:
                if (iArr[1] == 0) {
                    if (pt.f9203g[11] == 1) {
                        a3(2, 0);
                    }
                } else if (pt.f9203g[11] == 0) {
                    a3(2, 0);
                }
                break;
            case 36:
                if (iArr[1] == 0) {
                    if (pt.f9203g[65] == 1) {
                        a3(16, 0);
                    }
                } else if (pt.f9203g[65] == 0) {
                    a3(16, 0);
                }
                break;
            case 38:
                if (iArr[1] == 0) {
                    if (pt.f9203g[12] == 1) {
                        a3(8, 0);
                    }
                } else if (pt.f9203g[12] == 0) {
                    a3(8, 0);
                }
                break;
            case 39:
                int i2 = iArr[1];
                if (i2 == -2) {
                    a3(1, 1);
                    break;
                } else if (i2 == -1) {
                    a3(2, 1);
                    break;
                }
                break;
            case 41:
                if (iArr[1] == 0) {
                    a3(1, 3);
                } else {
                    a3(2, 3);
                }
                break;
            case 42:
                if (iArr[1] == 0) {
                    a3(1, 4);
                } else {
                    a3(2, 4);
                }
                break;
        }
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        if (pt.f9195c == 173) {
            otVar.f8832i = 1;
        } else {
            otVar.f8832i = 0;
        }
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42};
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4 = bArr[i2] & 255;
        if (i4 == 32) {
            byte b2 = bArr[i2 + 2];
            byte b3 = bArr[i2 + 3];
            this.f5783c = b2 & 255;
            int i5 = 0;
            while (true) {
                iArr = this.f5784d;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = this.f5783c;
                if (i6 == iArr[i5][0]) {
                    if (i6 == 0) {
                        break;
                    }
                    this.f5782b = i5;
                    break;
                }
                i5++;
            }
            int i7 = b3 & 255;
            if (i7 == 1) {
                if (i5 < iArr.length) {
                    l0.b0.l0(iArr[i5][1], 0);
                    return;
                }
                return;
            } else {
                if (i7 == 0) {
                    int i8 = this.f5782b;
                    if (i8 < iArr.length && i8 != 255) {
                        l0.b0.l0(iArr[i8][1], 1);
                    }
                    this.f5782b = 255;
                    return;
                }
                return;
            }
        }
        if (i4 != 33) {
            if (i4 == 36) {
                int i9 = bArr[i2 + 2] & 255;
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (i9 >> 6) & 1);
                    st.z0(1, (i9 >> 7) & 1);
                } else {
                    st.z0(2, (i9 >> 7) & 1);
                    st.z0(1, (i9 >> 6) & 1);
                }
                st.z0(4, (i9 >> 5) & 1);
                st.z0(3, (i9 >> 4) & 1);
                return;
            }
            if (i4 == 41) {
                st.m(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, 15616, true, 9248);
                return;
            }
            if (i4 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            } else {
                if (i4 == 125 && (bArr[i2 + 2] & 255) == 1) {
                    int i10 = i2 + 3;
                    l0.c0.a((bArr[i10] >> 3) & 1, (bArr[i10] >> 4) & 1, 0);
                    o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i10] & 255}, null, null);
                    return;
                }
                return;
            }
        }
        int i11 = bArr[i2 + 2] & 255;
        int i12 = bArr[i2 + 3] & 255;
        int i13 = bArr[i2 + 4] & 255;
        int i14 = bArr[i2 + 5] & 255;
        st.z0(10, (i11 >> 7) & 1);
        st.z0(11, (i11 >> 6) & 1);
        st.z0(12, (i11 >> 5) & 1);
        st.z0(68, (i11 >> 4) & 1);
        st.z0(13, (i11 >> 3) & 1);
        st.z0(65, (i11 >> 1) & 1);
        st.z0(53, (i11 >> 0) & 1);
        st.z0(18, (i12 >> 7) & 1);
        st.z0(19, (i12 >> 6) & 1);
        st.z0(20, (i12 >> 5) & 1);
        st.z0(21, i12 & 15);
        if (i13 == 0) {
            st.z0(27, -2);
        } else if (i13 == 16) {
            st.z0(27, -3);
        } else if (i13 < 1 || i13 > 15) {
            st.z0(27, -1);
        } else {
            st.z0(27, i13);
        }
        if (i14 == 0) {
            st.z0(28, -2);
            return;
        }
        if (i14 == 16) {
            st.z0(28, -3);
        } else if (i14 < 1 || i14 > 15) {
            st.z0(28, -1);
        } else {
            st.z0(28, i14);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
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
        if (i2 == 0 && iArr != null && iArr.length >= 2) {
            z.k.s(227, 199, 6, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5]);
        }
    }

    public final void a3(int i2, int i3) {
        if (i3 == 0) {
            z.k.s(227, -57, 6, i2, 0, 0, 0, 0, 0);
        } else if (i3 == 1) {
            z.k.s(227, -57, 6, 0, i2, 0, 0, 0, 0);
        } else if (i3 == 2) {
            z.k.s(227, -57, 6, 0, 0, i2, 0, 0, 0);
        } else if (i3 == 3) {
            z.k.s(227, -57, 6, 0, 0, 0, i2, 0, 0);
        } else if (i3 == 4) {
            z.k.s(227, -57, 6, 0, 0, 0, 0, i2, 0);
        } else if (i3 == 5) {
            z.k.s(227, -57, 6, 0, 0, 0, 0, 0, i2);
        }
        a.i.a0(50L);
        z.k.s(227, -57, 6, 0, 0, 0, 0, 0, 0);
    }
}
