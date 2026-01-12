# Some VH Addons

For *Minecraft THE Server*

## How to use

- Load with the *IntelliJ Idea*
- Write code!
- run `gradlew generateTransmogs`
- run `gradlew build`

## Structure

- `.idea` - project configuration
- `gradle` - gradle version and configuration
- `run` - minecraft runtime
- `src`
    - `main`
        - `java` - you java code!
        - `resources` - resources that will be added to final jar
        - `transmogs` - generated resources that will be added to final jar
- `transmogs` - definition of custom transmogs that this mod will add

## How to add transmog

- Create directory in `/transmogs`, name of the directory will be the ID
- Create `metadata.json`

```json5
{
  // sword | axe | trident | helmet | focus | etc
  "type": "axe",
  "displayName": "Hammer of Destiny",
  "discoverOnRoll": true,
  "allowTransmogrification": true,
  // what rarity should be this transmog treated as
  "rarity": "OMEGA",
  // files that should be copied to textures
  "textures": [
    "hammer_of_destiny.png",
    "hammer_of_destiny_e.png"
  ],
  // files that will be copied to models
  "models": [
    "hammer_of_destiny.json"
  ]
}
```

- Provide textures and models inside this directory
- run `gradlew generateTransmogs`
