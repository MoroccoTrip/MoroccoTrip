/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.drip_profile;

/** One interest card of the profile screen. */
final class Interest {

    private final String name;
    private final int image;
    private final boolean selectedByDefault;

    Interest(String name, int image, boolean selectedByDefault) {
        this.name = name;
        this.image = image;
        this.selectedByDefault = selectedByDefault;
    }

    String getName() { return name; }
    int getImage() { return image; }
    boolean isSelectedByDefault() { return selectedByDefault; }
}
