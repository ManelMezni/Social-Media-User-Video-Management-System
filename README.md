# Social Media User/Video Management System

A small Java OOP exercise modeling a simplified social network: users who
post videos, and likes/dislikes on those videos.

## Domain model

- **`model.UserSM`** — a user (id, email) with a growable array of posted
  videos (it starts at a shared initial size set via
  `UserSM.setNbPubInit(n)`, then doubles when full).
- **`model.Video`** — a video posted by a user (title, publish date/time,
  like/dislike counts). Its id is generated from the publish date/time and
  the author's id. Posting a video (`new Video(user, title, date)`)
  automatically adds it to that user's publication list.

## Project structure

```
Social-Media-User-Video-Management-System/
├── pom.xml
└── src/main/java/
    ├── model/   UserSM.java, Video.java
    └── app/     Main.java   # original scripted demo
               App.java    # interactive console front end (new)
```

## Running it

### Interactive front end
```bash
mvn compile exec:java
```

or without Maven:

```bash
javac -d out $(find src -name "*.java")
java -cp out app.App
```

`App` lets you set the initial publications array size, create users, post
videos, like/dislike a video, and print a user's full profile.

### Original scripted demo
`Main` still has the original hard-coded walkthrough from the exercise
(with expected output in comments):

```bash
java -cp out app.Main
```

## Notes

The original files had no package declaration at all (an unnamed/default
package) and were a single flat folder. They've been reorganized into a
standard Maven layout: `UserSM`/`Video` moved into a `model` package, and
`Main`/`App` into an `app` package, with imports added accordingly. No
business logic was changed.
