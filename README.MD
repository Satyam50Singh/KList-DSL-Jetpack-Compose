# KList DSL (Jetpack Compose)

A tiny, fluent DSL for building list screens with a `Modifier`-like chaining API.

## Usage
```kotlin
@Composable
fun HomeScreen(coinList: List<Coin>) {
    KList
        .padding(16.dp)
        .header("Coins")
        .items(coinList) { coin ->
            KListItem(coin)
        }
        .dividers()            // optional
        .clickable { any -> }  // optional
        .render()
}