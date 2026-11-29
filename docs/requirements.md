# Requirements

## Changing history

| Code     | Previous                                                                                   | Current or changing                                                                                                                     | Reasons                                                          |
|----------|--------------------------------------------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------|------------------------------------------------------------------|
| REQ-F-02 | The keyboard for typing answers have to be in 3 variants: BIN (0-1), HEX (0-F), DEC (0-9). | The keyboard for typing answers have to be in 2 variants: BIN (0-1), HEX (0-F)                                               | DEX don't need                                                   |
| REQ-S-03 | Min Android SDK 29, target SDK 36                                                          | Min Android SDK 29, target SDK 36 (based on current conditions)                                                              | Time goes                                                        |
| REQ-F-05 | User have to earn min score at one game session                                            |                                                                                                                              | The information about score points is in the [design](design.md) |
| REQ-F-14 |                                                                                            | Not strict. Contributors may add localization if it needs. Strings for localization are in Android resources                 | Why not? It's not my problem                                     |
| REQ-S-02 |                                                                                            | Not strict. I can transfer to CMP/KMP structure (by request), contributors can develop and maintain iOS version if it needs. | Why not? It's not my problem                                     |

## Functional

- REQ-F-01: User have to see a task of translating values from one counting system to another.
    - Because it's a main purpose if application.
- REQ-F-02: The keyboard for typing answers have to be in 2 variants: BIN (0-1), HEX (0-F).
    - Because it makes sense to create their own type of keyboard for own task.
    - Another approach with clicking on place of number is not universal. It is ideally for BIN entering but with another counting it would be the worst because the user have to click sixteen times (for example in HEX). So for specifying the same input workflow there will be keyboards with different buttons.
- REQ-F-03: Each variant of keyboard have to be the same height and have to change dependence of the task.
    - For comfortable UI.
- REQ-F-04: There are different levels of tasks *see [design](design.md)*
    - It's a different topics, so it make sense to divide them.
- REQ-F-05: User can't start the next level before he earned minimum score points from the previous one.
    - I think that the user have to train from least to last difficulty.
- REQ-F-06: Score depends on the speed of answer.
    - Because the app is for training fast recognizing patterns of values.
- REQ-F-07: For checking answer user have to click on button.
    - Not automatic checking when the position of numbers will be filled. It's for excluding enumeration of values.
- REQ-F-08: The button of checking answer is inactive before all numbers are not filled.
    - Exclude useless clicking.
- REQ-F-09: User have to see current position of input value. After clicking on a number the position's pointer must go
  next.
    - For visualizing user's input.
- REQ-F-10: User can click on position he needs and set a new value.
    - For changing his choice.
- REQ-F-11: There is some visualizing signal (red border or something else) on the wrong answer.
    - It needs "saying" user about an issue.
- REQ-F-12: User must have an opportunity for viewing his progress.
    - It makes sense knowing user's skills improving.
- REQ-F-13: User must have an opportunity for clearing his progress data.
    - Because it's a basic function for wiping data.
- REQ-F-14: Localization - English.
    - Because I don't wanna translate on other languages. Really there is a small amount of strings and intuitive
      vocabulary.
    - Not strict. Contributors may add localization if it needs. Strings for localization are in Android resources.

### Additional (changes)

## Non-functional

- REQ-NF-01: The data structure should be defined in [architecture](architecture.md)

## Special

- REQ-S-01: The project is open-source under Apache license.
    - Open-source because is not intended to be paid.
    - Not GNU GPL because it's just a game, not some system utility.
    - Not MIT because... just LLM's advice. I don't feel many differences between Apache and MIT.
- REQ-S-02: Supported platform - Android.
    - Not desktop because the app will be using in free time for fun.
    - Not iOS because it's not free. The app is open-source and free, so I don't wanna pay for iOS developer account.
    - Not strict. I can transfer to CMP/KMP structure (by request), contributors can develop and maintain iOS version if
      it needs.
- REQ-S-03: Min Android SDK 29, target SDK 36 (based on current conditions).
    - This range covers over 98% of devices.
- REQ-S-04: The store for publishing - F-Droid.
    - Not Google app store because I don't wanna register as an Android developer. Google may gonna fuck themselves with
      their requirements.