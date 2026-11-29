/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.assistant;

import androidx.annotation.StringRes;

import com.moroccotrip.app.R;

import java.util.Locale;
import java.util.regex.Pattern;

/** Chooses a fake reply from the words of the question. */
final class AiReplyService {

    // \b matches whole words: "eat" must not match "weather"
    private static final Pattern BUDGET = Pattern.compile("\\b300\\b");
    private static final Pattern FOOD = Pattern.compile("\\b(eat|food)\\b");

    private AiReplyService() {
    }

    @StringRes
    static int replyFor(String question) {
        String text = question.toLowerCase(Locale.ROOT);

        if (text.contains("marrakech")) {
            return R.string.ai_reply_marrakech;
        }
        if (BUDGET.matcher(text).find()) {
            return R.string.ai_reply_budget;
        }
        if (text.contains("day 2")) {
            return R.string.ai_reply_day_two;
        }
        if (FOOD.matcher(text).find()) {
            return R.string.ai_reply_food;
        }
        return R.string.ai_reply_default;
    }
}