package k0;

import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.os.Process;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.text.format.Time;
import app.App;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public class li extends nt {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f7578t = 255;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7580c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7581d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 25}, new int[]{16, 1}, new int[]{17, 5}, new int[]{18, 38}, new int[]{19, 55}, new int[]{20, 54}, new int[]{21, 13}, new int[]{22, 18}, new int[]{23, 6}, new int[]{24, 24}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f7582e = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 0}, new int[]{16, 1}, new int[]{17, 5}, new int[]{18, 38}, new int[]{19, 55}, new int[]{20, 54}, new int[]{21, 13}, new int[]{22, 18}, new int[]{23, 6}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f7583f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f7584g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f7585h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f7586i = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f7587j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7588k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f7589l = new e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7590m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7591n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f7592o = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f7593p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f7594q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7595r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f7596s = new g();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            if (u0.b.f17301a0 != 1) {
                z.k.s(227, -64, 8, 0, 0, 0, 0, 0, 0, 0, 0);
                return;
            }
            int i3 = u0.b.D;
            if (i3 != 1) {
                if (i3 == 3) {
                    z.k.s(227, -64, 8, 11, 0, 0, 0, 0, 0, 0, 0);
                    return;
                }
                if (i3 == 8 || i3 == 10) {
                    z.k.s(227, -64, 8, 8, 0, 0, 0, 0, 0, 0, 0);
                    return;
                } else if (i3 == 5) {
                    z.k.s(227, -64, 8, 7, 0, 0, 0, 0, 0, 0, 0);
                    return;
                } else {
                    if (i3 != 6) {
                        return;
                    }
                    z.k.s(227, -64, 8, 3, 0, 0, 0, 0, 0, 0, 0);
                    return;
                }
            }
            int i4 = w0.d.f17791h;
            if (i4 == 0) {
                i2 = 17;
            } else if (i4 != 1) {
                switch (i4) {
                    case 65536:
                        i2 = 1;
                        break;
                    case 65537:
                        i2 = 2;
                        break;
                    case 65538:
                        i2 = 3;
                        break;
                    default:
                        i2 = 0;
                        break;
                }
            } else {
                i2 = 18;
            }
            int i5 = w0.d.f17792i;
            z.k.s(227, -64, 8, 1, 1, i2, i5 & 255, (i5 >> 8) & 255, w0.d.f17793j, 0, 0);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = li.f7578t;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13 && li.f7578t == 13) {
                    z.k.s(227, 208, 2, 0, 0);
                }
                li.f7578t = u0.b.D;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            li liVar = li.this;
            byte b2 = (byte) (liVar.f7585h + 1);
            liVar.f7585h = b2;
            if (b2 > 5) {
                l0.b0.o0(liVar.f7586i);
                li.this.f7585h = (byte) 0;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = pt.f9191a;
            if (i2 == 2163127) {
                z.k.s(227, -18, 2, 144, 0);
            } else {
                if (i2 != 2228663) {
                    return;
                }
                z.k.s(227, -18, 2, 144, 1);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (u0.b.D == 8) {
                    li.this.n3((byte) 112, u0.b.l3);
                    a.i.a0(300L);
                    li.this.n3((byte) 113, u0.b.m3);
                } else {
                    li.this.n3((byte) 112, " ");
                    a.i.a0(300L);
                    li.this.n3((byte) 113, " ");
                }
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            boolean z2;
            int i3 = h0.c.E;
            boolean z3 = true;
            boolean z4 = i3 == 5 || i3 == 3 || i3 == 4;
            switch (i3) {
                case 0:
                default:
                    i2 = 0;
                    break;
                case 1:
                case 2:
                case 6:
                    i2 = 2;
                    break;
                case 3:
                case 4:
                case 5:
                    i2 = 1;
                    break;
            }
            if (li.this.f7590m != i2) {
                li.this.f7590m = i2;
                z2 = true;
            } else {
                z2 = false;
            }
            if (li.this.f7592o.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                li.this.f7592o = h0.c.f2498h;
                if (li.this.f7592o == null) {
                    li.this.f7592o = ProxyProperties.LOCAL_EXCL_LIST;
                    z3 = z2;
                }
            }
            if (z3) {
                li liVar = li.this;
                liVar.o3(liVar.f7590m, li.this.f7592o);
                if (li.this.f7591n != z4) {
                    li.this.f7591n = z4;
                    li.this.f7590m = 0;
                }
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / DateUtils.MINUTE_IN_MILLIS;
            int i2 = !DateFormat.is24HourFormat(App.c()) ? 1 : 0;
            if (li.this.f7594q == millis && li.this.f7595r == i2) {
                return;
            }
            li.this.f7594q = millis;
            li.this.f7595r = i2;
            z.k.s(227, -90, 6, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, (byte) time.second);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2 || iArr[0] != 68) {
            return;
        }
        if (iArr[1] == 9) {
            z.k.s(227, -88, 2, 0, 0);
        } else if (iArr[1] == 10) {
            z.k.s(227, -88, 2, 0, 1);
        }
    }

    @Override // k0.nt
    public void S2() {
        o1.y yVar = u0.c.f17381m;
        yVar.a(l0.c0.f13064n, 1);
        st.A(this.f7587j);
        switch (pt.f9191a) {
            case 786884:
                ot otVar = this.f8513a;
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8828e = 1;
                otVar.f8829f = 1;
                otVar.f8830g = 0;
                otVar.f8832i = 0;
                otVar.f8825b = 0;
                otVar.f8826c = 0;
                otVar.f8827d = 0;
                otVar.f8838o = 0;
                otVar.f8831h = 0;
                st.A(this.f7596s);
                yVar.a(this.f7583f, 1);
                o1.y yVar2 = u0.c.f17369a;
                yVar2.a(this.f7583f, 1);
                w0.e.f17810a.a(this.f7583f, 1);
                w0.e.f17814e.a(this.f7583f, 1);
                yVar2.a(this.f7584g, 1);
                yVar2.a(this.f7589l, 1);
                u0.c.f17383o.a(this.f7589l, 1);
                u0.c.f17384p.a(this.f7589l, 1);
                h0.d.f2525c.a(this.f7593p, 1);
                h0.d.f2523a.a(this.f7593p, 1);
                break;
            case 852420:
                ot otVar2 = this.f8513a;
                otVar2.f8824a = new String[]{"com.syu.canbus"};
                otVar2.f8828e = 1;
                otVar2.f8829f = 1;
                otVar2.f8830g = 0;
                otVar2.f8832i = 1;
                otVar2.f8825b = 0;
                otVar2.f8826c = 0;
                otVar2.f8827d = 0;
                otVar2.f8838o = 0;
                otVar2.f8831h = 0;
                break;
            case 1049028:
                ot otVar3 = this.f8513a;
                otVar3.f8824a = null;
                otVar3.f8828e = 1;
                otVar3.f8829f = 1;
                otVar3.f8830g = 0;
                otVar3.f8832i = 0;
                otVar3.f8825b = 0;
                otVar3.f8826c = 0;
                otVar3.f8827d = 0;
                otVar3.f8838o = 0;
                otVar3.f8831h = 0;
                break;
            case 2163127:
                ot otVar4 = this.f8513a;
                otVar4.f8824a = new String[]{"com.syu.canbus"};
                otVar4.f8828e = 1;
                otVar4.f8829f = 1;
                otVar4.f8830g = 0;
                otVar4.f8832i = 1;
                otVar4.f8825b = 0;
                otVar4.f8826c = 0;
                otVar4.f8827d = 0;
                otVar4.f8838o = 0;
                otVar4.f8831h = 0;
                st.A(this.f7596s);
                break;
            case 2163140:
                ot otVar5 = this.f8513a;
                otVar5.f8824a = new String[]{"com.syu.canbus"};
                otVar5.f8828e = 1;
                otVar5.f8829f = 1;
                otVar5.f8830g = 0;
                otVar5.f8832i = 0;
                otVar5.f8825b = 0;
                otVar5.f8826c = 0;
                otVar5.f8827d = 0;
                otVar5.f8838o = 0;
                otVar5.f8831h = 0;
                st.A(this.f7596s);
                yVar.a(this.f7583f, 1);
                o1.y yVar3 = u0.c.f17369a;
                yVar3.a(this.f7583f, 1);
                w0.e.f17810a.a(this.f7583f, 1);
                w0.e.f17814e.a(this.f7583f, 1);
                yVar3.a(this.f7584g, 1);
                u0.c.f17383o.a(this.f7589l, 1);
                u0.c.f17384p.a(this.f7589l, 1);
                yVar3.a(this.f7589l, 1);
                h0.d.f2525c.a(this.f7593p, 1);
                h0.d.f2523a.a(this.f7593p, 1);
                break;
            case 2228663:
                ot otVar6 = this.f8513a;
                otVar6.f8824a = new String[]{"com.syu.canbus"};
                otVar6.f8828e = 1;
                otVar6.f8829f = 1;
                otVar6.f8830g = 0;
                otVar6.f8832i = 1;
                otVar6.f8825b = 0;
                otVar6.f8826c = 0;
                otVar6.f8827d = 0;
                otVar6.f8838o = 0;
                otVar6.f8831h = 0;
                break;
            case 2294199:
            case 7537079:
                ot otVar7 = this.f8513a;
                otVar7.f8824a = new String[]{"com.syu.canbus"};
                otVar7.f8828e = 1;
                otVar7.f8829f = 1;
                otVar7.f8830g = 0;
                otVar7.f8832i = 1;
                otVar7.f8825b = 0;
                otVar7.f8826c = 0;
                otVar7.f8827d = 0;
                otVar7.f8838o = 0;
                otVar7.f8831h = 0;
                st.A(this.f7596s);
                break;
            case 2359735:
                ot otVar8 = this.f8513a;
                otVar8.f8824a = new String[]{"com.syu.canbus"};
                otVar8.f8828e = 1;
                otVar8.f8829f = 1;
                otVar8.f8830g = 0;
                otVar8.f8832i = 1;
                otVar8.f8825b = 0;
                otVar8.f8826c = 0;
                otVar8.f8827d = 0;
                otVar8.f8838o = 0;
                otVar8.f8831h = 0;
                st.A(this.f7596s);
                break;
            case 3539396:
                ot otVar9 = this.f8513a;
                otVar9.f8824a = new String[]{"com.syu.canbus"};
                otVar9.f8828e = 1;
                otVar9.f8829f = 1;
                otVar9.f8830g = 0;
                otVar9.f8832i = 0;
                otVar9.f8825b = 0;
                otVar9.f8826c = 0;
                otVar9.f8827d = 0;
                otVar9.f8838o = 0;
                otVar9.f8831h = 0;
                break;
            case 5571012:
                st.A(this.f7596s);
                ot otVar10 = this.f8513a;
                otVar10.f8824a = new String[]{"com.syu.canbus"};
                otVar10.f8828e = 1;
                otVar10.f8829f = 1;
                otVar10.f8830g = 0;
                otVar10.f8832i = 0;
                otVar10.f8825b = 0;
                otVar10.f8826c = 0;
                otVar10.f8827d = 0;
                otVar10.f8838o = 0;
                otVar10.f8831h = 0;
                break;
            case 8520119:
                ot otVar11 = this.f8513a;
                otVar11.f8824a = null;
                otVar11.f8828e = 1;
                otVar11.f8829f = 1;
                otVar11.f8830g = 0;
                otVar11.f8832i = 1;
                otVar11.f8825b = 0;
                otVar11.f8826c = 0;
                otVar11.f8827d = 0;
                otVar11.f8838o = 0;
                otVar11.f8831h = 0;
                st.A(this.f7596s);
                break;
            case 13697476:
                ot otVar12 = this.f8513a;
                otVar12.f8824a = new String[]{"com.syu.canbus"};
                otVar12.f8828e = 1;
                otVar12.f8829f = 1;
                otVar12.f8830g = 0;
                otVar12.f8832i = 1;
                otVar12.f8825b = 0;
                otVar12.f8826c = 0;
                otVar12.f8827d = 0;
                otVar12.f8838o = 0;
                otVar12.f8831h = 0;
                break;
            case 14614967:
                ot otVar13 = this.f8513a;
                otVar13.f8824a = new String[]{"com.syu.canbus"};
                otVar13.f8828e = 1;
                otVar13.f8829f = 1;
                otVar13.f8830g = 0;
                otVar13.f8832i = 1;
                otVar13.f8825b = 0;
                otVar13.f8826c = 0;
                otVar13.f8827d = 0;
                otVar13.f8838o = 0;
                otVar13.f8831h = 0;
                st.A(this.f7596s);
                break;
        }
        this.f8513a.f8836m = new int[]{68};
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2;
        int[][] iArr2;
        byte b3 = bArr[i2];
        if (b3 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        }
        if (b3 == 71) {
            st.z0(171, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(172, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(173, bArr[i2 + 6] & 255);
            st.z0(174, bArr[i2 + 7] & 255);
            st.z0(175, bArr[i2 + 8] & 255);
            st.z0(176, bArr[i2 + 9] & 255);
            st.z0(177, bArr[i2 + 10] & 255);
            st.z0(178, ((bArr[i2 + 11] << 8) & 65280) | (bArr[i2 + 12] & 255));
            st.z0(179, ((bArr[i2 + 13] << 8) & 65280) | (bArr[i2 + 14] & 255));
            st.z0(180, bArr[i2 + 15] & 255);
            st.z0(181, ((bArr[i2 + 16] << 8) & 65280) | (bArr[i2 + 17] & 255));
            st.z0(182, bArr[i2 + 18] & 255);
            st.z0(183, ((bArr[i2 + 19] << 8) & 65280) | (bArr[i2 + 20] & 255));
            st.z0(184, bArr[i2 + 21] & 255);
            st.z0(185, bArr[i2 + 22] & 255);
            return;
        }
        if (b3 == 125) {
            int i4 = bArr[i2 + 2] & 255;
            if (i4 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i5 = i2 + 3;
                    l0.c0.b((bArr[i5] >> 3) & 1, (bArr[i5] >> 4) & 1, 0);
                    return;
                } else {
                    int i6 = i2 + 3;
                    l0.c0.a((bArr[i6] >> 3) & 1, (bArr[i6] >> 4) & 1, 0);
                    return;
                }
            }
            if (i4 == 3) {
                int i7 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i7);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i7}, null, null);
                return;
            } else {
                if (i4 != 8) {
                    return;
                }
                this.f7588k = true;
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                return;
            }
        }
        if (b3 == 56) {
            int i8 = pt.f9191a;
            if (i8 == 2163127 || i8 == 2228663 || i8 == 14614967 || i8 == 2294199 || i8 == 2359735) {
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                byte b6 = bArr[i2 + 4];
                byte b7 = bArr[i2 + 5];
                byte b8 = bArr[i2 + 6];
                byte b9 = bArr[i2 + 7];
                byte b10 = bArr[i2 + 8];
                byte b11 = bArr[i2 + 9];
                st.z0(99, b4 & 255);
                st.z0(112, b5 & 255);
                st.z0(125, b6 & 255);
                st.z0(138, b7 & 255);
                st.z0(98, b8 & 255);
                st.z0(111, b9 & 255);
                st.z0(124, b10 & 255);
                st.z0(137, b11 & 255);
                return;
            }
            return;
        }
        if (b3 == 57) {
            int i9 = pt.f9191a;
            if (i9 == 2163127 || i9 == 2228663 || i9 == 2294199 || i9 == 14614967 || i9 == 2359735) {
                byte b12 = bArr[i2 + 2];
                byte b13 = bArr[i2 + 3];
                st.z0(150, (b12 >> 7) & 1);
                st.z0(151, (b12 >> 6) & 1);
                st.z0(152, (b12 >> 5) & 1);
                st.z0(153, (b12 >> 4) & 1);
                st.z0(154, (b12 >> 3) & 1);
                st.z0(155, (b12 >> 2) & 1);
                st.z0(159, (b13 >> 7) & 1);
                st.z0(160, (b13 >> 6) & 1);
                st.z0(161, (b13 >> 5) & 1);
                st.z0(156, (b13 >> 4) & 1);
                st.z0(157, (b13 >> 3) & 1);
                st.z0(158, (b13 >> 2) & 1);
                return;
            }
            return;
        }
        switch (b3) {
            case 32:
                byte b14 = bArr[i2 + 2];
                byte b15 = bArr[i2 + 3];
                this.f7580c = b14 & 255;
                if (pt.f9191a == 8520119) {
                    int i10 = 0;
                    while (true) {
                        iArr2 = this.f7582e;
                        if (i10 < iArr2.length) {
                            int i11 = this.f7580c;
                            if (i11 != iArr2[i10][0]) {
                                i10++;
                            } else if (i11 != 0) {
                                this.f7579b = i10;
                            }
                        }
                    }
                    if ((b15 & 255) == 0) {
                        int i12 = this.f7579b;
                        if (i12 < iArr2.length && i12 != 255) {
                            l0.b0.l0(iArr2[i12][1], 1);
                        }
                        this.f7579b = 255;
                    } else if (i10 < iArr2.length) {
                        l0.b0.l0(iArr2[i10][1], 0);
                    }
                    break;
                } else {
                    int i13 = 0;
                    while (true) {
                        iArr = this.f7581d;
                        if (i13 < iArr.length) {
                            int i14 = this.f7580c;
                            if (i14 != iArr[i13][0]) {
                                i13++;
                            } else if (i14 != 0) {
                                this.f7579b = i13;
                            }
                        }
                    }
                    if ((b15 & 255) == 0) {
                        int i15 = this.f7579b;
                        if (i15 < iArr.length && i15 != 255) {
                            l0.b0.l0(iArr[i15][1], 1);
                            l0.b0.o0(this.f7586i);
                            this.f7585h = (byte) 0;
                        }
                        this.f7579b = 255;
                        break;
                    } else if (i13 < iArr.length && (b2 = this.f7585h) == 0) {
                        this.f7585h = (byte) (b2 + 1);
                        l0.b0.l0(iArr[i13][1], 0);
                        l0.b0.a(this.f7586i);
                        break;
                    }
                }
                break;
            case 33:
                int i16 = bArr[i2 + 2] & 255;
                int i17 = bArr[i2 + 3] & 255;
                int i18 = i2 + 4;
                int i19 = bArr[i18] & 255;
                int i20 = i2 + 5;
                int i21 = bArr[i20] & 255;
                int i22 = bArr[i2 + 6] & 255;
                int i23 = bArr[i2 + 7] & 255;
                st.z0(10, (i16 >> 7) & 1);
                st.z0(11, (i16 >> 6) & 1);
                st.z0(12, (i16 >> 5) & 1);
                st.z0(26, (i16 >> 4) & 1);
                st.z0(13, (i16 >> 3) & 1);
                st.z0(14, (i16 >> 2) & 1);
                st.z0(15, (i16 >> 1) & 1);
                st.z0(38, (i16 >> 0) & 1);
                st.z0(18, (i17 >> 7) & 1);
                st.z0(19, (i17 >> 6) & 1);
                st.z0(20, (i17 >> 5) & 1);
                st.z0(63, (i17 >> 4) & 1);
                st.z0(21, i17 & 15);
                st.z0(37, ((i19 >> 7) & 1) | ((i21 >> 7) & 1));
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i19 = bArr[i20] & 255;
                    i21 = bArr[i18] & 255;
                }
                int i24 = i19 & 127;
                if (i24 == 0) {
                    st.z0(27, -2);
                } else if (i24 != 31) {
                    st.z0(27, i24);
                } else {
                    st.z0(27, -3);
                }
                int i25 = 127 & i21;
                if (i25 == 0) {
                    st.z0(28, -2);
                } else if (i25 != 31) {
                    st.z0(28, i25);
                } else {
                    st.z0(28, -3);
                }
                st.z0(65, (i22 >> 7) & 1);
                st.z0(16, (i22 >> 6) & 1);
                st.z0(54, (i22 >> 5) & 1);
                st.z0(52, (i22 >> 4) & 1);
                st.z0(53, (i22 >> 3) & 1);
                st.z0(86, (i22 >> 0) & 7);
                st.z0(29, (i23 >> 4) & 15);
                st.z0(30, i23 & 15);
                st.z0(58, (bArr[i2 + 8] >> 7) & 1);
                break;
            case 34:
                int i26 = pt.f9191a;
                if (i26 == 14614967 || i26 == 786884 || i26 == 2163140) {
                    u0.d.R2(l0.c0.h1(bArr[i2 + 2] & 255));
                    u0.d.S2(l0.c0.h1(bArr[i2 + 3] & 255));
                    u0.d.T2(l0.c0.h1(bArr[i2 + 4] & 255));
                    u0.d.U2(l0.c0.h1(bArr[i2 + 5] & 255));
                } else {
                    u0.d.R2(l0.c0.F1(bArr[i2 + 2] & 255));
                    u0.d.S2(l0.c0.F1(bArr[i2 + 3] & 255));
                    u0.d.T2(l0.c0.F1(bArr[i2 + 4] & 255));
                    u0.d.U2(l0.c0.F1(bArr[i2 + 5] & 255));
                }
                break;
            case 35:
                int i27 = i2 + 2;
                int i28 = bArr[i27] & 255;
                int i29 = i2 + 3;
                int i30 = bArr[i29] & 255;
                int i31 = i2 + 4;
                int i32 = bArr[i31] & 255;
                int i33 = i2 + 5;
                int i34 = bArr[i33] & 255;
                if (i28 == 0 && i30 == 0 && i32 == 0 && i34 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i28 || l0.c0.f13058h != i30 || l0.c0.f13059i != i32 || l0.c0.f13060j != i34) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i28;
                l0.c0.f13058h = i30;
                l0.c0.f13059i = i32;
                l0.c0.f13060j = i34;
                int i35 = pt.f9191a;
                if (i35 == 14614967 || i35 == 786884 || i35 == 2163140) {
                    u0.d.D2(l0.c0.h1(bArr[i27] & 255));
                    u0.d.E2(l0.c0.h1(bArr[i29] & 255));
                    u0.d.F2(l0.c0.h1(bArr[i31] & 255));
                    u0.d.G2(l0.c0.h1(bArr[i33] & 255));
                } else {
                    u0.d.D2(l0.c0.F1(bArr[i27] & 255));
                    u0.d.E2(l0.c0.F1(bArr[i29] & 255));
                    u0.d.F2(l0.c0.F1(bArr[i31] & 255));
                    u0.d.G2(l0.c0.F1(bArr[i33] & 255));
                }
                break;
            case 36:
                byte b16 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (b16 >> 6) & 1);
                    st.z0(1, (b16 >> 7) & 1);
                } else {
                    st.z0(2, (b16 >> 7) & 1);
                    st.z0(1, (b16 >> 6) & 1);
                }
                st.z0(4, (b16 >> 5) & 1);
                st.z0(3, (b16 >> 4) & 1);
                st.z0(5, (b16 >> 3) & 1);
                st.z0(0, (b16 >> 2) & 1);
                int i36 = i2 + 4;
                st.z0(186, (bArr[i36] >> 4) & 15);
                st.z0(187, (bArr[i36] >> 0) & 15);
                st.z0(188, (bArr[i2 + 5] >> 7) & 1);
                break;
            case 37:
                if (pt.f9191a == 8520119) {
                    u0.d.R2((bArr[i2 + 2] & 255) / 15);
                    u0.d.S2((bArr[i2 + 3] & 255) / 15);
                    u0.d.T2((bArr[i2 + 4] & 255) / 15);
                    u0.d.U2((bArr[i2 + 5] & 255) / 15);
                }
                break;
            case 38:
                if (pt.f9191a == 8520119) {
                    u0.d.D2((bArr[i2 + 2] & 255) / 15);
                    u0.d.E2((bArr[i2 + 3] & 255) / 15);
                    u0.d.F2((bArr[i2 + 4] & 255) / 15);
                    u0.d.G2((bArr[i2 + 5] & 255) / 15);
                }
                break;
            case 39:
                u0.d.A3(((bArr[i2 + 4] & 255) * 5) + 650);
                break;
            case 40:
                if (pt.f9191a == 8520119) {
                    byte b17 = bArr[i2 + 2];
                    byte b18 = bArr[i2 + 3];
                    if (!this.f7588k) {
                        st.m(b17, b18, 7840, true, 5340);
                    }
                }
                break;
            case 41:
                if (pt.f9191a != 8520119) {
                    byte b19 = bArr[i2 + 2];
                    byte b20 = bArr[i2 + 3];
                    if (!this.f7588k) {
                        st.m(b19, b20, 32768, false, 9728);
                    }
                }
                break;
            default:
                switch (b3) {
                    case 64:
                        int i37 = bArr[i2 + 2] & 255;
                        int i38 = bArr[i2 + 3] & 255;
                        int i39 = bArr[i2 + 4] & 255;
                        int i40 = bArr[i2 + 5] & 255;
                        int i41 = bArr[i2 + 6] & 255;
                        if (i37 == 0) {
                            st.z0(98, i38 & 255);
                            st.z0(99, i39 & 255);
                            st.z0(100, (i40 >> 7) & 1);
                            st.z0(101, (i40 >> 6) & 1);
                            st.z0(102, (i40 >> 5) & 1);
                            st.z0(103, (i40 >> 4) & 1);
                            st.z0(104, (i41 >> 7) & 1);
                            st.z0(105, (i41 >> 6) & 1);
                            st.z0(106, (i41 >> 5) & 1);
                            st.z0(107, (i41 >> 4) & 1);
                            st.z0(108, (i41 >> 3) & 1);
                            st.z0(109, (i41 >> 2) & 1);
                            st.z0(110, (i41 >> 1) & 1);
                            break;
                        } else if (i37 == 1) {
                            st.z0(111, i38 & 255);
                            st.z0(112, i39 & 255);
                            st.z0(113, (i40 >> 7) & 1);
                            st.z0(114, (i40 >> 6) & 1);
                            st.z0(115, (i40 >> 5) & 1);
                            st.z0(116, (i40 >> 4) & 1);
                            st.z0(117, (i41 >> 7) & 1);
                            st.z0(118, (i41 >> 6) & 1);
                            st.z0(119, (i41 >> 5) & 1);
                            st.z0(120, (i41 >> 4) & 1);
                            st.z0(121, (i41 >> 3) & 1);
                            st.z0(122, (i41 >> 2) & 1);
                            st.z0(123, (i41 >> 1) & 1);
                            break;
                        } else if (i37 == 2) {
                            st.z0(124, i38 & 255);
                            st.z0(125, i39 & 255);
                            st.z0(126, (i40 >> 7) & 1);
                            st.z0(127, (i40 >> 6) & 1);
                            st.z0(128, (i40 >> 5) & 1);
                            st.z0(129, (i40 >> 4) & 1);
                            st.z0(130, (i41 >> 7) & 1);
                            st.z0(131, (i41 >> 6) & 1);
                            st.z0(132, (i41 >> 5) & 1);
                            st.z0(133, (i41 >> 4) & 1);
                            st.z0(134, (i41 >> 3) & 1);
                            st.z0(135, (i41 >> 2) & 1);
                            st.z0(136, (i41 >> 1) & 1);
                            break;
                        } else if (i37 == 3) {
                            st.z0(137, i38 & 255);
                            st.z0(138, i39 & 255);
                            st.z0(139, (i40 >> 7) & 1);
                            st.z0(140, (i40 >> 6) & 1);
                            st.z0(141, (i40 >> 5) & 1);
                            st.z0(142, (i40 >> 4) & 1);
                            st.z0(143, (i41 >> 7) & 1);
                            st.z0(144, (i41 >> 6) & 1);
                            st.z0(145, (i41 >> 5) & 1);
                            st.z0(146, (i41 >> 4) & 1);
                            st.z0(147, (i41 >> 3) & 1);
                            st.z0(148, (i41 >> 2) & 1);
                            st.z0(149, (i41 >> 1) & 1);
                            break;
                        }
                        break;
                    case 65:
                        int i42 = i2 + 2;
                        st.z0(163, (bArr[i42] >> 4) & 15);
                        st.z0(164, (bArr[i42] >> 3) & 1);
                        st.z0(165, (bArr[i42] >> 2) & 1);
                        int i43 = i2 + 3;
                        st.z0(166, (bArr[i43] >> 4) & 15);
                        st.z0(167, (bArr[i43] >> 3) & 1);
                        st.z0(168, (bArr[i43] >> 2) & 1);
                        st.z0(169, (bArr[i43] >> 0) & 3);
                        int i44 = i2 + 4;
                        st.z0(189, (bArr[i44] >> 7) & 1);
                        st.z0(190, (bArr[i44] >> 4) & 7);
                        st.z0(191, (bArr[i44] >> 0) & 15);
                        break;
                    case 66:
                        if (pt.f9191a == 2359735) {
                            int i45 = i2 + 2;
                            st.z0(Process.MEDIA_UID, bArr[i45] & 255);
                            if ((bArr[i45] & 255) == 0) {
                                st.a(0);
                            } else {
                                st.a(1);
                            }
                            break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        o1.y yVar = u0.c.f17381m;
        yVar.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        yVar.d(this.f7583f);
        o1.y yVar2 = u0.c.f17369a;
        yVar2.d(this.f7583f);
        w0.e.f17810a.d(this.f7583f);
        w0.e.f17814e.d(this.f7583f);
        yVar2.d(this.f7584g);
        yVar2.d(this.f7589l);
        st.r0(this.f7596s);
        st.r0(this.f7587j);
        u0.c.f17383o.d(this.f7589l);
        u0.c.f17384p.d(this.f7589l);
        h0.d.f2525c.d(this.f7593p);
        h0.d.f2523a.d(this.f7593p);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 192) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, -57, 6, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5]);
            return;
        }
        if (i2 == 1) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, -58, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, -48, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 3) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, -112, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 4) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, -57, 7, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], iArr[6]);
            return;
        }
        if (i2 != 1003) {
            if (i2 != 1005) {
                return;
            }
            z.k.s(227, -89, 1, iArr[0] + 5);
        } else {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] == 1) {
                z.k.s(227, -89, 1, 0);
            } else {
                z.k.s(227, -89, 1, 1);
            }
        }
    }

    public final void n3(byte b2, String str) throws UnsupportedEncodingException {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        byte[] bytes = str.getBytes("Windows-936");
        int[] iArr = new int[36];
        iArr[0] = 227;
        iArr[1] = b2;
        iArr[2] = 33;
        iArr[3] = 2;
        int length = bytes.length <= 30 ? bytes.length : 30;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2 + 4] = bytes[i2];
        }
        iArr[length + 4] = 0;
        z.k.s(iArr);
    }

    public final void o3(int i2, String str) {
        if (str == null) {
            return;
        }
        char[] charArray = str.toCharArray();
        int[] iArr = new int[charArray.length + 5];
        iArr[0] = -29;
        iArr[1] = -59;
        iArr[2] = (byte) (charArray.length + 2);
        iArr[3] = (byte) i2;
        iArr[4] = 1;
        if (i2 == 1) {
            for (int i3 = 0; i3 < str.length(); i3++) {
                iArr[5 + i3] = (byte) charArray[i3];
            }
        }
        z.k.s(iArr);
    }
}
