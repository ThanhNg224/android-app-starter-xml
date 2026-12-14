package com.example.androidcorebase

import android.view.View
import androidx.core.widget.NestedScrollView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.Espresso.pressBack
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isCompletelyDisplayed
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.isSelected
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {
    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun homeTab_isSelectedByDefault() {
        onView(withId(R.id.homeFragment)).check(matches(isSelected()))
        onView(withId(R.id.tvGreeting))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.appshell_home_greeting)))
    }

    @Test
    fun bottomNavigation_switchesBetweenTopLevelDestinations() {
        onView(withId(R.id.demoFragment)).perform(click())
        onView(withId(R.id.tvCount)).check(matches(isDisplayed()))

        onView(withId(R.id.designSystemFragment)).perform(click())
        onView(withText(R.string.design_system_headline_sample)).check(matches(isDisplayed()))

        onView(withId(R.id.demoFragment)).perform(click())
        onView(withId(R.id.tvCount)).check(matches(isDisplayed()))
    }

    @Test
    fun demoCounterAction_isReachableByScrolling() {
        onView(withId(R.id.demoFragment)).perform(click())
        activityRule.scenario.onActivity { activity ->
            activity.findViewById<NestedScrollView>(R.id.demoScrollView).fullScroll(View.FOCUS_DOWN)
        }
        onView(withId(R.id.btnIncrement)).check(matches(isCompletelyDisplayed()))
    }

    @Test
    fun uiKitExample_hasObservableFeedback() {
        onView(withId(R.id.designSystemFragment)).perform(click())
        onView(withId(R.id.btnPrimaryDemo)).perform(scrollTo(), click())
        onView(withText(R.string.design_system_primary_confirmation)).check(matches(isDisplayed()))
    }

    @Test
    fun settingsAction_doesNotStackDuplicates() {
        onView(withId(R.id.actionSettings)).perform(click())

        onView(withText(R.string.settings_personalization_section)).check(matches(isDisplayed()))
        onView(withId(R.id.actionSettings)).perform(click())
        pressBack()
        onView(withId(R.id.homeFragment)).check(matches(isSelected()))
    }
}
