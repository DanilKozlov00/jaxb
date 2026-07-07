package com.lge.car;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.os.SystemProperties;
import android.util.Log;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class LgeCarTimeConfigLoader {
    private static final String DEFAULT_TIMEZONE = "timezone";
    private static final String ELEMENT_NAME_ITEM = "item";
    private static final String ELEMENT_NAME_OPERATOR = "OPERATOR";
    private static final String ELEMENT_NAME_OPINFO = "opinfo";
    private static final String ELEMENT_NAME_PROFILE = "profile";
    private static final String ELEMENT_NAME_PROFILES = "profiles";
    private static final String ROOT_ELEMENT = "LgeCarTimeConfig";
    private static final String TAG = "LgeCarTimeConfigLoader";
    private final Context mContext;
    private String mDefaultTimeZone;
    private final int mXmlConfiguration;

    LgeCarTimeConfigLoader(Context context, int xmlConfiguration) {
        this.mContext = context;
        this.mXmlConfiguration = xmlConfiguration;
        loadTimeConfigValue();
    }

    public String getDefaultTimeZone() {
        Log.d(LgeCarLog.TAG_TIME, "default timezone : " + this.mDefaultTimeZone);
        return this.mDefaultTimeZone;
    }

    private final void beginDocument(XmlPullParser parser, String firstElementName) throws XmlPullParserException, IOException {
        int type;
        do {
            type = parser.next();
            if (type == 2) {
                break;
            }
        } while (type != 1);
        if (type != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String first = parser.getName();
        if (!firstElementName.equals(first)) {
            throw new XmlPullParserException("Unexpected start tag: found " + first + ", expected " + firstElementName);
        }
    }

    private final void nextElement(XmlPullParser parser) throws XmlPullParserException, IOException {
        int type;
        do {
            type = parser.next();
            if (type == 2) {
                return;
            }
        } while (type != 1);
    }

    protected final void skipCurrentElement(XmlPullParser parser) throws XmlPullParserException, IOException {
        nextElement(parser);
        Log.d(LgeCarLog.TAG_TIME, "[skipCurrentElement] nextElement : " + parser.getName());
        if (ELEMENT_NAME_OPINFO.equals(parser.getName()) || ELEMENT_NAME_PROFILE.equals(parser.getName())) {
            return;
        }
        while (parser.next() != 1) {
            if (ELEMENT_NAME_ITEM.equals(parser.getName())) {
                nextElement(parser);
            }
            Log.d(LgeCarLog.TAG_TIME, "[skipCurrentElement] currentElement : " + parser.getName() + " " + parser.getEventType());
            if (ELEMENT_NAME_PROFILE.equals(parser.getName())) {
                return;
            }
        }
    }

    private void loadTimeConfigValue() {
        XmlResourceParser parser = this.mContext.getResources().getXml(this.mXmlConfiguration);
        String operator = SystemProperties.get("ro.product.brand", "");
        Log.d(LgeCarLog.TAG_TIME, "ro.product.brand : " + operator);
        if (parser == null) {
            return;
        }
        try {
            beginDocument(parser, ELEMENT_NAME_PROFILES);
            while (true) {
                if (ELEMENT_NAME_PROFILES.equals(parser.getName())) {
                    nextElement(parser);
                }
                if (ELEMENT_NAME_PROFILE.equals(parser.getName())) {
                    nextElement(parser);
                }
                if (parser.getEventType() != 1) {
                    if (ELEMENT_NAME_OPINFO.equals(parser.getName())) {
                        String opinfo = parser.getAttributeValue(null, "operator");
                        Log.d(LgeCarLog.TAG_TIME, "Current operator is " + opinfo);
                        if (operator.equals(opinfo)) {
                            readConfigValue(parser);
                        } else {
                            skipCurrentElement(parser);
                        }
                    }
                } else {
                    return;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    private void readConfigValue(XmlPullParser parser) throws XmlPullParserException, IOException {
        while (ELEMENT_NAME_OPINFO.equals(parser.getName())) {
            nextElement(parser);
        }
        while (ELEMENT_NAME_ITEM.equals(parser.getName())) {
            String key = parser.getAttributeValue(null, "name");
            if (key != null) {
                int type = parser.next();
                if (type == 4 && key.equals(DEFAULT_TIMEZONE)) {
                    this.mDefaultTimeZone = parser.getText();
                }
            }
            nextElement(parser);
        }
    }
}
