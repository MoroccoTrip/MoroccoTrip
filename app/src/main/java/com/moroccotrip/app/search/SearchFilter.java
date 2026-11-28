/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.search;

import androidx.annotation.StringRes;

import com.moroccotrip.app.R;

/** Filter chips of the search screen. */
enum SearchFilter {
    ALL(null, R.string.search_filter_all, R.string.search_noun_all),
    PLACE("PLACE", R.string.search_filter_place, R.string.search_noun_place),
    ACTIVITY("ACTIVITY", R.string.search_filter_activity, R.string.search_noun_activity),
    CITY("CITY", R.string.search_filter_city, R.string.search_noun_city);

    /** Value of "type" in data.json. Null means every type. */
    final String type;

    @StringRes
    final int label;

    @StringRes
    final int noun;

    SearchFilter(String type, @StringRes int label, @StringRes int noun) {
        this.type = type;
        this.label = label;
        this.noun = noun;
    }
}