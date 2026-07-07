package com.ecarx.config_plugin.repo.network.body;

import com.ecarx.config_plugin.utils.base.EncryptUtils;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class MachineInfoBody {

    @SerializedName("mpuSwVersion")
    private String A;

    @SerializedName("openApiVersion")
    private String B;

    @SerializedName("openApiVersionCode")
    private String C;

    @SerializedName("adaptApiVersion")
    private String D;

    @SerializedName("adaptApiVersionCode")
    private String E;

    @SerializedName("exParam")
    private String F;

    @SerializedName("appsInfo")
    private String G;

    @SerializedName("appType")
    private String a;

    @SerializedName("deviceType")
    private String b;

    @SerializedName("deviceName")
    private String c;

    @SerializedName("productManufacturer")
    private String d;

    @SerializedName("productBrand")
    private String e;

    @SerializedName("productModel")
    private String f;

    @SerializedName("productBoard")
    private String g;

    @SerializedName("productDevice")
    private String h;

    @SerializedName("buildId")
    private String i;

    @SerializedName("buildDisplayId")
    private String j;

    @SerializedName("releaseTime")
    private String k;

    @SerializedName("releaseVersion")
    private String l;

    @SerializedName("sdkVersion")
    private String m;

    @SerializedName("ihuSize")
    private String n;

    @SerializedName("ihuDensity")
    private String o;

    @SerializedName("hwVersion")
    private String p;

    @SerializedName("swVersion")
    private String q;

    @SerializedName("swVersionCode")
    private String r;

    @SerializedName("baseSwVersion")
    private String s;

    @SerializedName("baseSwVersionCode")
    private String t;

    @SerializedName("tboxHwVersion")
    private String u;

    @SerializedName("tboxSwVersion")
    private String v;

    @SerializedName("tboxSwVersionCode")
    private String w;

    @SerializedName("mcuHwVersion")
    private String x;

    @SerializedName("mcuSwVersion")
    private String y;

    @SerializedName("mpuHwVersion")
    private String z;

    public String a() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }

    public String b() {
        return this.b;
    }

    public void b(String str) {
        this.b = str;
    }

    public String c() {
        return this.c;
    }

    public void c(String str) {
        this.c = str;
    }

    public String d() {
        return this.d;
    }

    public void d(String str) {
        this.d = str;
    }

    public String e() {
        return this.e;
    }

    public void e(String str) {
        this.e = str;
    }

    public String f() {
        return this.f;
    }

    public void f(String str) {
        this.f = str;
    }

    public String g() {
        return this.g;
    }

    public void g(String str) {
        this.g = str;
    }

    public String h() {
        return this.h;
    }

    public void h(String str) {
        this.h = str;
    }

    public String i() {
        return this.i;
    }

    public void i(String str) {
        this.i = str;
    }

    public String j() {
        return this.j;
    }

    public void j(String str) {
        this.j = str;
    }

    public String k() {
        return this.k;
    }

    public void k(String str) {
        this.k = str;
    }

    public String l() {
        return this.l;
    }

    public void l(String str) {
        this.l = str;
    }

    public String m() {
        return this.m;
    }

    public void m(String str) {
        this.m = str;
    }

    public String n() {
        return this.n;
    }

    public void n(String str) {
        this.n = str;
    }

    public String o() {
        return this.o;
    }

    public void o(String str) {
        this.o = str;
    }

    public String p() {
        return this.p;
    }

    public void p(String str) {
        this.p = str;
    }

    public String q() {
        return this.q;
    }

    public void q(String str) {
        this.q = str;
    }

    public String r() {
        return this.r;
    }

    public void r(String str) {
        this.r = str;
    }

    public String s() {
        return this.s;
    }

    public void s(String str) {
        this.s = str;
    }

    public String t() {
        return this.t;
    }

    public void t(String str) {
        this.t = str;
    }

    public String u() {
        return this.u;
    }

    public void u(String str) {
        this.u = str;
    }

    public String v() {
        return this.v;
    }

    public void v(String str) {
        this.v = str;
    }

    public String w() {
        return this.w;
    }

    public void w(String str) {
        this.w = str;
    }

    public String x() {
        return this.x;
    }

    public void x(String str) {
        this.x = str;
    }

    public String y() {
        return this.y;
    }

    public void y(String str) {
        this.y = str;
    }

    public String z() {
        return this.z;
    }

    public void z(String str) {
        this.z = str;
    }

    public String A() {
        return this.A;
    }

    public void A(String str) {
        this.A = str;
    }

    public String B() {
        return this.B;
    }

    public void B(String str) {
        this.B = str;
    }

    public String C() {
        return this.C;
    }

    public void C(String str) {
        this.C = str;
    }

    public String D() {
        return this.D;
    }

    public void D(String str) {
        this.D = str;
    }

    public String E() {
        return this.E;
    }

    public void E(String str) {
        this.E = str;
    }

    public String F() {
        return this.F;
    }

    public void F(String str) {
        this.F = str;
    }

    public void a(String str, String str2, String str3, String str4) {
        this.F = str + "&" + str2 + "&" + str3 + "&ecarxId=" + str4;
    }

    public String G() {
        return this.G;
    }

    public void G(String str) {
        this.G = str;
    }

    public String toString() {
        return "MachineInfoBody{appType='" + this.a + "', deviceType='" + this.b + "', productName='" + this.c + "', productManufacturer='" + this.d + "', productBrand='" + this.e + "', productModel='" + this.f + "', productBoard='" + this.g + "', productDevice='" + this.h + "', buildId='" + this.i + "', buildDisplayId='" + this.j + "', buildDateUtc='" + this.k + "', buildVersionRelease='" + this.l + "', buildVersionSdk='" + this.m + "', deviceSize='" + this.n + "', deviceDensity='" + this.o + "', hwVersion='" + this.p + "', swVersion='" + this.q + "', swVersionCode='" + this.r + "', baseSwVersion='" + this.s + "', baseSwVersionCode='" + this.t + "', tboxHwVersion='" + this.u + "', tboxSwVersion='" + this.v + "', tboxSwVersionCode='" + this.w + "', mcuHwVersion='" + this.x + "', mcuSwVersion='" + this.y + "', mpuHwVersion='" + this.z + "', mpuSwVersion='" + this.A + "', openApiVersion='" + this.B + "', openApiVersionCode='" + this.C + "', adaptApiVersion='" + this.D + "', adaptApiVersionCode='" + this.E + "', exParam='" + this.F + "', appsInfo='" + EncryptUtils.b(this.G) + "'}";
    }
}
