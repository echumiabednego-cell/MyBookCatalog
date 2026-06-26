package com.example.mybookcatalog;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class AppNavigationTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testMainHeaderIsVisible() {
        onView(withText("My Book Catalog")).check(matches(isDisplayed()));
    }

    @Test
    public void testNavigateToFeaturedBookDetail() {
        // Click on the first featured card (The Last Ember)
        onView(withId(R.id.card_featured)).perform(click());

        // Verify we are on the detail screen and the title matches
        onView(withId(R.id.text_detail_title)).check(matches(withText("The Last Ember")));
        onView(withId(R.id.text_detail_author)).check(matches(withText("Daniel Roth")));
    }

    @Test
    public void testPurchaseButtonExistsOnDetail() {
        // Click on a featured card to go to details
        onView(withId(R.id.card_featured_quantum)).perform(click());

        // Check if purchase button is displayed
        onView(withId(R.id.button_purchase)).check(matches(isDisplayed()));
        onView(withId(R.id.button_purchase)).check(matches(withText("Purchase with Mobile Money")));
    }
}
