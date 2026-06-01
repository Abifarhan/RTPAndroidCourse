# 📂 PROJECT PLAN - 5 SEQUENTIAL LEARNING PROJECTS
## Real-Time Transaction Pipeline Course Implementation

**Overview**: Progressive skill-building through 5 hands-on projects, designed to reinforce each module's concepts before moving to advanced topics.

**Total Duration**: 6-7 weeks (aligned with course timeline)  
**Difficulty Progression**: Beginner → Intermediate → Advanced  
**Final Output**: Portfolio-ready Real-Time Transaction Pipeline  

---

# 🎯 PROJECT OVERVIEW

| # | Project | Week | Focus | Durasi | Deliverable |
|---|---------|------|-------|--------|-------------|
| 0 | **Starter Template** | Setup | Scaffolding | 30 min | Pre-built project structure |
| 1 | **Component Library** | 1 | Atomic Design | 2-3 hrs | 10+ reusable Compose components |
| 2 | **Todo App with Architecture** | 2 | Clean Architecture | 3-4 hrs | Working app with 3-layer structure |
| 3 | **Real-Time Chat UI** | 3-4 | Jetpack Compose | 5-6 hrs | Beautiful animated screens |
| 4 | **Offline-First Transaction App** | 5 | System Design | 6-8 hrs | Resilient real-time application |
| 5 | **CAPSTONE: Build From Scratch** | 6-7 | Full Integration | 8-10 hrs | Complete Real-Time Pipeline |

**TOTAL**: 25-32 hours hands-on coding

---

# 🗂️ REPOSITORY STRUCTURE (MONOREPO)

Repository ini menggunakan **Gradle Multi-Module (monorepo)**: satu root project berisi banyak modul aplikasi Android yang **berdiri sendiri**. Setiap modul punya `MainActivity` + launcher sendiri, sehingga **bisa di-Run/Debug terpisah** lewat dropdown konfigurasi di Android Studio.

```
RealtimeTransactionPipeline/   (root Gradle project — "RTP Android Course")
├── project1-component-library/   # Project 1 — Atomic Design
├── project2-todo-app/            # Project 2 — Clean Architecture
├── project3-chat-ui/             # Project 3 — Jetpack Compose
├── project4-transaction-app/     # Project 4 — System Design
├── project5-capstone/            # Project 5 — Full Integration
├── gradle/
│   └── libs.versions.toml        # Version catalog (dibagikan ke semua modul)
├── settings.gradle.kts           # Mendaftarkan semua modul (include)
└── build.gradle.kts              # Konfigurasi root
```

**Detail tiap modul:**

| Modul Gradle | `applicationId` / namespace | Run config |
|--------------|------------------------------|------------|
| `:project1-component-library` | `com.afproject.rtp.project1` | P1 · Component Library |
| `:project2-todo-app` | `com.afproject.rtp.project2` | P2 · Todo App |
| `:project3-chat-ui` | `com.afproject.rtp.project3` | P3 · Chat UI |
| `:project4-transaction-app` | `com.afproject.rtp.project4` | P4 · Transaction App |
| `:project5-capstone` | `com.afproject.rtp.project5` | P5 · Capstone |

> Karena setiap modul punya `applicationId` berbeda, kelima aplikasi bisa **terpasang berdampingan** di satu device/emulator.

**Cara menjalankan:**

- **Android Studio**: pilih modul pada dropdown run configuration (di samping tombol Run ▶️), lalu Run.
- **Command line** (build APK debug satu modul):
  ```powershell
  .\gradlew.bat :project1-component-library:assembleDebug
  ```
- **Build semua modul sekaligus**:
  ```powershell
  .\gradlew.bat assembleDebug
  ```

> Nama root project di Android Studio: **"RTP Android Course"**. Modul `:app` template default sudah dihapus agar repo hanya berisi 5 project pembelajaran yang jelas penamaannya — tidak ada lagi "app utama" yang membingungkan.

---

# 📋 DETAILED PROJECT SPECIFICATIONS

---

## PROJECT 0: STARTER TEMPLATE ⚙️
### Week: Setup (Before Week 1)
### Duration: 30 minutes

### 📌 Overview
Pre-configured Android project dengan folder structure siap pakai. Student fokus belajar, bukan setup.

### 🎯 Learning Objectives
- Familiar dengan project structure
- Understand layer separation
- Ready untuk Project 1

### 📂 Project Structure
```
RealtimeTransactionPipeeline/
├── app/
│   ├── src/main/
│   │   ├── kotlin/com/yourname/rtpipeline/
│   │   │   ├── presentation/
│   │   │   │   ├── ui/
│   │   │   │   │   ├── screens/
│   │   │   │   │   ├── components/
│   │   │   │   │   │   ├── atoms/
│   │   │   │   │   │   ├── molecules/
│   │   │   │   │   │   └── organisms/
│   │   │   │   │   ├── theme/
│   │   │   │   │   └── MainActivity.kt
│   │   │   │   └── viewmodel/
│   │   │   ├── domain/
│   │   │   │   ├── models/
│   │   │   │   ├── repository/
│   │   │   │   └── usecase/
│   │   │   ├── data/
│   │   │   │   ├── local/
│   │   │   │   ├── remote/
│   │   │   │   └── repository/
│   │   │   └── di/
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── gradle/
├── build.gradle.kts
└── settings.gradle.kts
```

### 📦 Pre-configured Dependencies
```kotlin
// build.gradle.kts
dependencies {
    // Compose
    implementation("androidx.compose.ui:ui:1.5.0")
    implementation("androidx.compose.material3:material3:1.1.0")
    
    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.1")
    
    // Hilt
    implementation("com.google.dagger:hilt-android:2.47")
    kapt("com.google.dagger:hilt-compiler:2.47")
    
    // Room
    implementation("androidx.room:room-runtime:2.5.2")
    kapt("androidx.room:room-compiler:2.5.2")
    
    // Retrofit
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    
    // Testing
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.mockito.kotlin:mockito-kotlin:5.1.0")
    androidTestImplementation("androidx.compose.ui:ui-test-junit4:1.5.0")
}
```

### 🛠️ Setup Tasks
- [ ] Download/clone template project
- [ ] Verify folder structure matches specification
- [ ] Run build (Gradle sync)
- [ ] Inspect each layer's purpose

### 📦 Deliverable
- Project template ready to use
- All folders created with placeholder files
- Dependencies configured

### 🔗 Resources
- Gradle documentation
- Android Architecture Components guide

---

## PROJECT 1: COMPONENT LIBRARY 🎨
### Week: 1 (Atomic Design)
### Duration: 2-3 hours

### 📌 Overview
Build a production-ready Compose component library mengikuti Atomic Design methodology.

### 🎯 Learning Objectives
- ✅ Understand Atomic Design (Atoms, Molecules, Organisms)
- ✅ Create reusable Compose components
- ✅ Implement design tokens & theming
- ✅ Support dark mode
- ✅ Write Compose previews

### 📋 Requirements

#### **ATOMS** (5-6 components)
```kotlin
// src/main/kotlin/com/yourname/rtpipeline/presentation/ui/components/atoms/

1. AtomButton.kt
   - Primary, Secondary, Outlined variants
   - Small, Medium, Large sizes
   - Loading state
   - Disabled state
   
2. AtomTextField.kt
   - Label, placeholder, error message
   - Icon support (leading/trailing)
   - Password visibility toggle
   
3. AtomCheckbox.kt
   - Checked/unchecked states
   - Disabled state
   - Custom colors
   
4. AtomBadge.kt
   - Status badges (success, error, warning)
   - Dismissible option
   
5. AtomCard.kt
   - Elevation levels
   - Corner radius variations
   - Padding options
   
6. AtomSpinner/Loader.kt
   - Circular progress indicator
   - Linear progress indicator
```

#### **MOLECULES** (3-4 components)
```kotlin
// src/main/kotlin/com/yourname/rtpipeline/presentation/ui/components/molecules/

1. FormField.kt
   - Combines TextInput + Label + Error message
   - State management (focus, error)
   
2. TransactionCard.kt
   - Displays transaction data
   - Combines atoms (amount badge, status badge)
   
3. SearchBar.kt
   - Text input + clear button + search icon
   - Debounced search callback
   
4. SegmentedButton.kt
   - Multiple button options
   - Single/multi selection
```

#### **DESIGN TOKENS**
```kotlin
// src/main/kotlin/com/yourname/rtpipeline/presentation/ui/theme/

1. DesignTokens.kt
   object Colors {
       val Primary = Color(0xFF6200EE)
       val Secondary = Color(0xFF03DAC6)
       val Success = Color(0xFF4CAF50)
       val Error = Color(0xFFB00020)
       // Light & dark variants
   }
   
   object Spacing {
       val XS = 4.dp
       val SM = 8.dp
       val MD = 16.dp
       val LG = 24.dp
       val XL = 32.dp
   }
   
   object Typography {
       val HeadingXL = TextStyle(...)
       val Heading = TextStyle(...)
       val Body = TextStyle(...)
       val Caption = TextStyle(...)
   }
```

#### **COMPOSE PREVIEWS**
```kotlin
// Use @Preview annotations
@Preview(showBackground = true)
@Composable
fun PreviewAtomButton() {
    AtomButton("Click Me")
}

@Preview(showBackground = true, uiMode = UI_MODE_NIGHT_YES)
@Composable
fun PreviewAtomButtonDark() {
    AtomButton("Click Me")
}
```

### 📝 Code Examples

**Example: AtomButton.kt**
```kotlin
@Composable
fun AtomButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: ButtonVariant = ButtonVariant.Primary,
    size: ButtonSize = ButtonSize.Medium,
    enabled: Boolean = true,
    isLoading: Boolean = false,
) {
    Button(
        onClick = onClick,
        modifier = modifier.then(
            when (size) {
                ButtonSize.Small -> Modifier.height(32.dp)
                ButtonSize.Medium -> Modifier.height(40.dp)
                ButtonSize.Large -> Modifier.height(48.dp)
            }
        ),
        enabled = enabled && !isLoading,
        colors = when (variant) {
            ButtonVariant.Primary -> ButtonDefaults.buttonColors(
                containerColor = Color.Primary
            )
            ButtonVariant.Secondary -> ButtonDefaults.buttonColors(
                containerColor = Color.Secondary
            )
            ButtonVariant.Outlined -> ButtonDefaults.outlinedButtonColors()
        }
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(16.dp),
                strokeWidth = 2.dp
            )
        } else {
            Text(text)
        }
    }
}

enum class ButtonVariant {
    Primary, Secondary, Outlined
}

enum class ButtonSize {
    Small, Medium, Large
}
```

### ✅ Checklist
- [ ] Create 6 Atom components dengan variants
- [ ] Create 4 Molecule components
- [ ] Define DesignTokens object
- [ ] Write @Preview annotations untuk semua
- [ ] Support dark/light theme
- [ ] Test in Android Studio preview

### 📦 Deliverable
```
GitHub Repository:
├── components/
│   ├── atoms/
│   │   ├── AtomButton.kt
│   │   ├── AtomTextField.kt
│   │   ├── AtomCheckbox.kt
│   │   ├── AtomBadge.kt
│   │   ├── AtomCard.kt
│   │   └── AtomSpinner.kt
│   ├── molecules/
│   │   ├── FormField.kt
│   │   ├── TransactionCard.kt
│   │   ├── SearchBar.kt
│   │   └── SegmentedButton.kt
│   └── theme/
│       ├── DesignTokens.kt
│       ├── Color.kt
│       └── Type.kt
└── README.md (Component showcase & usage)
```

### 🧪 Testing
- [ ] Compose preview for each component
- [ ] Test light + dark mode
- [ ] Test disabled/loading states
- [ ] Manual testing on device

### 📚 Resources
- [Jetpack Compose documentation](https://developer.android.com/compose)
- [Atomic Design by Brad Frost](https://atomicdesign.bradfrost.com/)
- [Material Design 3](https://m3.material.io/)

### ⏱️ Time Allocation
```
Research & planning: 20 min
Atoms implementation: 60 min
Molecules implementation: 30 min
Design tokens & theming: 25 min
Preview & testing: 15 min
TOTAL: 2.5 hours
```

---

## PROJECT 2: TODO APP WITH ARCHITECTURE 🏗️
### Week: 2 (Clean Architecture)
### Duration: 3-4 hours

### 📌 Overview
Build a complete Todo app implementing Clean Architecture (3-layer pattern: Presentation, Domain, Data).

### 🎯 Learning Objectives
- ✅ Understand 3-layer architecture
- ✅ Separate concerns (UI, business logic, data)
- ✅ Use ViewModels for state management
- ✅ Implement Repository pattern
- ✅ Setup Hilt dependency injection
- ✅ Write testable code

### 📊 Architecture Layers

#### **PRESENTATION LAYER**
```
presentation/
├── ui/
│   ├── screens/
│   │   ├── TodoListScreen.kt (show list, add item)
│   │   └── TodoDetailScreen.kt (edit item)
│   ├── components/
│   │   ├── TodoItem.kt (molecule)
│   │   └── TodoForm.kt (organism)
│   └── theme/
├── viewmodel/
│   └── TodoViewModel.kt (StateFlow-based)
└── state/
    ├── UiState.kt (sealed class)
    └── TodoUiEvent.kt
```

#### **DOMAIN LAYER**
```
domain/
├── models/
│   └── Todo.kt (data class with business rules)
├── repository/
│   └── TodoRepository.kt (interface)
└── usecase/
    ├── GetTodosUseCase.kt
    ├── AddTodoUseCase.kt
    ├── UpdateTodoUseCase.kt
    └── DeleteTodoUseCase.kt
```

#### **DATA LAYER**
```
data/
├── local/
│   ├── TodoDatabase.kt (Room)
│   └── TodoEntity.kt
├── remote/
│   └── TodoApiService.kt (mock for now)
└── repository/
    └── TodoRepositoryImpl.kt
```

### 📋 Features
1. **Display Todos** - Show list from local database
2. **Add Todo** - Create new with form validation
3. **Edit Todo** - Update existing todo
4. **Delete Todo** - Remove from list
5. **Mark Complete** - Toggle completion status
6. **Error Handling** - Show user-friendly messages

### 💻 Code Structure

**Domain Model** (domain/models/Todo.kt)
```kotlin
data class Todo(
    val id: Int = 0,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
) {
    // Business rules
    val isValid: Boolean get() = title.isNotBlank()
}

sealed class UiState {
    object Loading : UiState()
    data class Success(val todos: List<Todo>) : UiState()
    data class Error(val message: String) : UiState()
}
```

**Repository Interface** (domain/repository/TodoRepository.kt)
```kotlin
interface TodoRepository {
    fun getTodos(): Flow<List<Todo>>
    suspend fun addTodo(todo: Todo): Int
    suspend fun updateTodo(todo: Todo)
    suspend fun deleteTodo(id: Int)
}
```

**ViewModel** (presentation/viewmodel/TodoViewModel.kt)
```kotlin
@HiltViewModel
class TodoViewModel @Inject constructor(
    private val addTodoUseCase: AddTodoUseCase,
    private val getTodosUseCase: GetTodosUseCase,
    private val updateTodoUseCase: UpdateTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase,
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()
    
    init {
        loadTodos()
    }
    
    fun loadTodos() {
        viewModelScope.launch {
            getTodosUseCase()
                .map { todos -> UiState.Success(todos) as UiState }
                .onStart { emit(UiState.Loading) }
                .catch { error -> emit(UiState.Error(error.message ?: "Unknown error")) }
                .collect { _uiState.value = it }
        }
    }
    
    fun addTodo(title: String, description: String) {
        viewModelScope.launch {
            try {
                val todo = Todo(title = title, description = description)
                addTodoUseCase(todo)
                loadTodos()
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Failed to add todo")
            }
        }
    }
    
    // ... other methods
}
```

**Repository Implementation** (data/repository/TodoRepositoryImpl.kt)
```kotlin
class TodoRepositoryImpl(
    private val database: TodoDatabase,
    private val todoDao: TodoDao,
) : TodoRepository {
    
    override fun getTodos(): Flow<List<Todo>> = todoDao.getAllTodos()
        .map { entities -> entities.map { it.toDomain() } }
    
    override suspend fun addTodo(todo: Todo): Int {
        return todoDao.insert(todo.toEntity()).toInt()
    }
    
    override suspend fun updateTodo(todo: Todo) {
        todoDao.update(todo.toEntity())
    }
    
    override suspend fun deleteTodo(id: Int) {
        todoDao.delete(id)
    }
}
```

**Hilt Setup** (di/RepositoryModule.kt)
```kotlin
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    
    @Provides
    fun provideTodoRepository(
        database: TodoDatabase,
    ): TodoRepository {
        return TodoRepositoryImpl(database, database.todoDao())
    }
}
```

### ✅ Checklist
- [ ] Define Todo domain model with business rules
- [ ] Create TodoRepository interface
- [ ] Implement 4 UseCases (Get, Add, Update, Delete)
- [ ] Create Room database & DAO
- [ ] Implement TodoRepositoryImpl
- [ ] Setup Hilt modules
- [ ] Build TodoViewModel with StateFlow
- [ ] Create UI screens (List + Detail)
- [ ] Implement navigation between screens
- [ ] Test data flow through layers
- [ ] Error handling

### 📦 Deliverable
- Complete Todo app with 3-layer architecture
- User can CRUD todos
- Clean separation of concerns
- DI setup complete
- Production-ready code structure

### 🧪 Manual Testing
- [ ] Add todo → appears in list
- [ ] Edit todo → data persists
- [ ] Delete todo → removed from UI
- [ ] Mark complete → visual update
- [ ] Offline → data from cache
- [ ] Network error → graceful fallback

### 📚 Resources
- [Clean Architecture Guide](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [Hilt Documentation](https://developer.android.com/training/dependency-injection/hilt-android)
- [Room Documentation](https://developer.android.com/training/data-storage/room)
- [ViewModel Documentation](https://developer.android.com/topic/libraries/architecture/viewmodel)

### ⏱️ Time Allocation
```
Architecture planning: 30 min
Domain layer setup: 45 min
Data layer + Room: 45 min
Presentation layer + ViewModel: 45 min
UI screens build: 30 min
Testing & debugging: 15 min
TOTAL: 3.5 hours
```

---

## PROJECT 3: REAL-TIME CHAT UI 💬
### Week: 3-4 (Jetpack Compose)
### Duration: 5-6 hours

### 📌 Overview
Build beautiful, animated chat UI dengan Compose. Focus pada state management, recomposition optimization, dan animations.

### 🎯 Learning Objectives
- ✅ State management dengan StateFlow
- ✅ Compose recomposition optimization
- ✅ Animations & transitions
- ✅ LazyColumn with key()
- ✅ Side effects (LaunchedEffect)
- ✅ Navigation between screens

### 📋 App Features

**Screenshots/Screens**:
1. **Chat List Screen** - List of conversations
2. **Chat Detail Screen** - Messages + input field
3. **Message bubbles** - Different alignment (sent/received)
4. **Animations** - Message appear animation, typing indicator

### 💻 Code Structure

**Models** (domain/models/)
```kotlin
data class Message(
    val id: Int,
    val senderId: Int,
    val text: String,
    val timestamp: Long,
    val isRead: Boolean = false,
)

data class Conversation(
    val id: Int,
    val otherUserName: String,
    val lastMessage: String,
    val unreadCount: Int = 0,
)
```

**ViewModel** (presentation/viewmodel/ChatViewModel.kt)
```kotlin
@HiltViewModel
class ChatViewModel(
    // ... dependencies
) : ViewModel() {
    
    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages.asStateFlow()
    
    private val _inputText = MutableStateFlow("")
    val inputText: StateFlow<String> = _inputText.asStateFlow()
    
    fun sendMessage(text: String) {
        // Add message logic
    }
    
    fun updateInput(text: String) {
        _inputText.value = text
    }
}
```

**Main Chat Screen** (presentation/ui/screens/ChatDetailScreen.kt)
```kotlin
@Composable
fun ChatDetailScreen(
    conversationId: Int,
    viewModel: ChatViewModel = hiltViewModel(),
) {
    val messages by viewModel.messages.collectAsStateWithLifecycle()
    val inputText by viewModel.inputText.collectAsStateWithLifecycle()
    
    LaunchedEffect(conversationId) {
        viewModel.loadMessages(conversationId)
    }
    
    Column(modifier = Modifier.fillMaxSize()) {
        // Messages list
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            reverseLayout = true,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = messages,
                key = { it.id }  // Optimization!
            ) { message ->
                MessageBubble(message)
            }
        }
        
        Divider()
        
        // Message input
        ChatInputField(
            value = inputText,
            onValueChange = viewModel::updateInput,
            onSend = viewModel::sendMessage
        )
    }
}
```

**Message Bubble Component** (presentation/ui/components/MessageBubble.kt)
```kotlin
@Composable
fun MessageBubble(
    message: Message,
    modifier: Modifier = Modifier,
    isSent: Boolean = true,  // or determine from context
) {
    // Slide in animation
    val slideAnimation by animateDpAsState(
        targetValue = if (isSent) 0.dp else 0.dp
    )
    
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        horizontalArrangement = if (isSent) Arrangement.End else Arrangement.Start
    ) {
        Card(
            modifier = Modifier
                .widthIn(max = 250.dp)
                .animateContentSize(),
            backgroundColor = if (isSent) Color.Primary else Color.Secondary,
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    message.text,
                    color = Color.White,
                )
                Text(
                    formatTime(message.timestamp),
                    fontSize = 10.sp,
                    color = Color.White.copy(alpha = 0.7f)
                )
            }
        }
    }
}
```

### ✅ Checklist
- [ ] Create Message & Conversation models
- [ ] Build ChatViewModel with StateFlow
- [ ] Create messages repository (mock data)
- [ ] Build chat list screen with LazyColumn
- [ ] Build chat detail screen
- [ ] Design message bubbles (sent/received)
- [ ] Add message input field
- [ ] Implement send message logic
- [ ] Add animations (slide, fade)
- [ ] Optimize recomposition with keys
- [ ] Setup navigation between screens
- [ ] Test scrolling performance

### 📦 Deliverable
- Beautiful chat UI built with Compose
- Smooth animations & interactions
- Optimized performance (no unnecessary recompositions)
- Navigation working between screens
- Ready for real backend integration

### 🧪 Manual Testing
- [ ] Messages appear & scroll smoothly
- [ ] Message bubbles align correctly (sent/received)
- [ ] Animations smooth (no jank)
- [ ] Input field works
- [ ] Tap to send works
- [ ] Navigation back/forward works
- [ ] Layout inspector shows no recomposition spam

### 📚 Resources
- [Jetpack Compose Documentation](https://developer.android.com/compose)
- [State Management in Compose](https://developer.android.com/jetpack/compose/state)
- [Compose Performance](https://developer.android.com/jetpack/compose/performance)
- [Animations in Compose](https://developer.android.com/jetpack/compose/animation)

### ⏱️ Time Allocation
```
Models & ViewModel: 60 min
Chat list screen: 60 min
Chat detail screen: 60 min
Message bubbles & design: 45 min
Animations: 45 min
Navigation & polish: 30 min
TOTAL: 5.5 hours
```

---

## PROJECT 4: OFFLINE-FIRST TRANSACTION APP 🔄
### Week: 5 (System Design Android)
### Duration: 6-8 hours

### 📌 Overview
Build production-ready transaction app dengan offline-first architecture. Focus pada multi-stage pipeline, sync queue, dan error resilience.

### 🎯 Learning Objectives
- ✅ Offline-first architecture with cache-first pattern
- ✅ Real-time transaction pipeline (3-stage)
- ✅ Sync queue & conflict resolution
- ✅ Error handling & retries
- ✅ Flow operators & reactive patterns
- ✅ Performance optimization (batching, caching)

### 📊 Architecture Overview

```
┌─────────────────────────────────────────────┐
│           Presentation Layer                │
│   (Compose UI, ViewModel, StateFlow)        │
└──────────────────┬──────────────────────────┘
                   │
┌──────────────────▼──────────────────────────┐
│           Domain Layer                      │
│   (Entities, Repository Interfaces,         │
│    UseCases, Business Rules)                │
└──────────────────┬──────────────────────────┘
                   │
┌──────────────────▼──────────────────────────┐
│           Data Layer                        │
│   ┌─────────────────────────────────────┐   │
│   │  Local (SQLite + Sync Queue)        │   │
│   │  - Transactions DB                  │   │
│   │  - SyncQueue DB                     │   │
│   └─────────────────────────────────────┘   │
│   ┌─────────────────────────────────────┐   │
│   │  Remote (HTTP + WebSocket)          │   │
│   │  - REST API calls                   │   │
│   │  - WebSocket for real-time updates  │   │
│   └─────────────────────────────────────┘   │
│   ┌─────────────────────────────────────┐   │
│   │  Repository Impl (Sync Logic)       │   │
│   │  - Cache-first pattern              │   │
│   │  - Conflict resolution              │   │
│   │  - Retry logic                      │   │
│   └─────────────────────────────────────┘   │
└─────────────────────────────────────────────┘
```

### 📋 Features

#### **Core Features**
1. **View Transactions** - List with infinite scroll
2. **Create Transaction** - Form with validation
3. **Track Status** - 3-stage pipeline (Validation → Processing → Completion)
4. **Sync Queue** - Queue unsent transactions offline
5. **Real-time Updates** - WebSocket for new transactions
6. **Error Recovery** - Retry with exponential backoff

#### **Technical Features**
1. **Offline-first** - Works without internet
2. **Auto-sync** - Sync queue when online
3. **Conflict Resolution** - Latest timestamp wins
4. **Performance** - Batch inserts, TTL cache
5. **Error Handling** - User-friendly messages

### 💻 Code Structure

**Models** (domain/models/)
```kotlin
@JvmInline
value class TransactionId(val value: String)

@JvmInline
value class Money(val value: Double)

data class Transaction(
    val id: TransactionId,
    val senderId: String,
    val recipientId: String,
    val amount: Money,
    val status: TransactionStatus,
    val timestamp: Long,
    val description: String,
    val syncedAt: Long? = null,  // For offline tracking
)

enum class TransactionStatus {
    VALIDATION, PROCESSING, COMPLETED, FAILED
}

data class SyncQueueItem(
    val id: Int = 0,
    val transaction: Transaction,
    val retryCount: Int = 0,
    val lastError: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
)
```

**Pipeline Flow** (data/repository/TransactionRepositoryImpl.kt)
```kotlin
class TransactionRepositoryImpl(
    private val apiService: TransactionApiService,
    private val database: TransactionDatabase,
    private val syncQueue: SyncQueueManager,
) : TransactionRepository {
    
    override fun getTransactions(): Flow<List<Transaction>> = flow {
        // Cache-first: emit local data immediately
        database.getTransactionsFlow()
            .collect { cached ->
                emit(cached)
                
                // Try to sync with server
                try {
                    val latest = apiService.getTransactions()
                    database.updateTransactions(latest)
                    emit(latest)
                } catch (e: Exception) {
                    Log.w("Sync", "Offline, using cache")
                }
            }
    }
    
    override suspend fun processTransaction(
        transaction: Transaction
    ): Flow<PipelineStage> = flow {
        try {
            // Stage 1: Validation
            emit(PipelineStage.Validation)
            val validated = validateTransaction(transaction)
            
            // Stage 2: Processing (API call)
            emit(PipelineStage.Processing)
            val processed = apiService.processTransaction(validated)
            
            // Stage 3: Completion
            emit(PipelineStage.Completion)
            database.saveTransaction(processed)
            
        } catch (e: NetworkException) {
            // Queue for later sync
            syncQueue.add(transaction)
            emit(PipelineStage.Queued)
        } catch (e: Exception) {
            emit(PipelineStage.Error(e.message))
        }
    }
}
```

**Flow Operators** (data/repository/FlowExtensions.kt)
```kotlin
// Batch transactions before writing to database
fun <T> Flow<T>.collectBatches(batchSize: Int): Flow<List<T>> = flow {
    val batch = mutableListOf<T>()
    collect { value ->
        batch.add(value)
        if (batch.size >= batchSize) {
            emit(batch.toList())
            batch.clear()
        }
    }
}

// Retry with exponential backoff
fun <T> Flow<T>.retryWithExponentialBackoff(
    maxRetries: Int = 3,
    initialDelay: Long = 100,
): Flow<T> = flow {
    var retryCount = 0
    var currentDelay = initialDelay
    
    while (retryCount < maxRetries) {
        try {
            collect { emit(it) }
            return@flow
        } catch (e: Exception) {
            retryCount++
            if (retryCount >= maxRetries) throw e
            
            delay(currentDelay)
            currentDelay *= 2
        }
    }
}

// Debounce for search
val searchResults = searchQuery
    .debounce(300)
    .map { repository.search(it) }
    .flatten()
```

**ViewModel** (presentation/viewmodel/TransactionViewModel.kt)
```kotlin
@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val repository: TransactionRepository,
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()
    
    private val _pipelineStage = MutableStateFlow<PipelineStage?>(null)
    val pipelineStage: StateFlow<PipelineStage?> = _pipelineStage.asStateFlow()
    
    fun loadTransactions() {
        viewModelScope.launch {
            repository.getTransactions()
                .map { UiState.Success(it) as UiState }
                .onStart { emit(UiState.Loading) }
                .catch { emit(UiState.Error(it.message ?: "Error")) }
                .collect { _uiState.value = it }
        }
    }
    
    fun processTransaction(transaction: Transaction) {
        viewModelScope.launch {
            repository.processTransaction(transaction)
                .collect { stage ->
                    _pipelineStage.value = stage
                    if (stage is PipelineStage.Completed) {
                        loadTransactions()
                    }
                }
        }
    }
}
```

### ✅ Checklist
- [ ] Define Transaction model with value classes
- [ ] Create SyncQueue database schema
- [ ] Implement cache-first repository
- [ ] Build 3-stage pipeline
- [ ] Implement sync queue manager
- [ ] Create retry logic with exponential backoff
- [ ] Build Flow operators (batching, debouncing)
- [ ] Create transaction UI screens
- [ ] Show pipeline stage progress
- [ ] Handle offline/online transitions
- [ ] Implement conflict resolution
- [ ] Performance optimization (batching, caching)
- [ ] Error handling & user messages

### 📦 Deliverable
- Production-ready transaction app
- Offline-first with auto-sync
- Real-time pipeline with progress tracking
- Resilient error handling
- Performance optimized

### 🧪 Manual Testing
- [ ] Load transactions (online)
- [ ] Create transaction (queue if offline)
- [ ] Turn off internet → app still works
- [ ] Turn on internet → auto-sync queue
- [ ] Watch pipeline progress
- [ ] Retry failed transaction
- [ ] Check database persists data
- [ ] Verify no data loss

### 📚 Resources
- [Offline-First Architecture](https://www.inkitt.com/stories/3526228)
- [Room Database Best Practices](https://developer.android.com/training/data-storage/room)
- [Kotlin Flow Documentation](https://kotlinlang.org/docs/flow.html)
- [Coroutines Best Practices](https://developer.android.com/kotlin/coroutines/coroutines-best-practices)

### ⏱️ Time Allocation
```
Models & schemas: 60 min
Repository & cache-first: 90 min
Pipeline & sync queue: 90 min
Flow operators & retry: 60 min
UI screens: 60 min
Testing & optimization: 30 min
TOTAL: 6.5 hours
```

---

## PROJECT 5: CAPSTONE - BUILD FROM SCRATCH 🚀
### Week: 6-7 (Full Integration)
### Duration: 8-10 hours

### 📌 Overview
**Integration Project**: Combine ALL concepts (Atomic Design, Clean Architecture, Compose, System Design) to build complete Real-Time Transaction Pipeline from scratch.

### 🎯 Learning Objectives
- ✅ Integrate all 4 architectural layers
- ✅ Build production-ready application
- ✅ Implement complete feature set
- ✅ Optimize performance & UX
- ✅ Write clean, testable code
- ✅ Create portfolio-ready project

### 📋 Full Feature Set

**User Features**
1. Authentication (mock login)
2. Dashboard with transaction summary
3. Transaction list with infinite scroll
4. Send transaction (form with validation)
5. Transaction details/history
6. Search & filter
7. Notifications for new transactions
8. Settings (dark mode, profile)
9. Offline support with sync queue
10. Real-time updates via WebSocket

**Technical Features**
1. **Atomic Design Components** - All reusable
2. **3-Layer Architecture** - Clean separation
3. **Jetpack Compose** - Modern UI
4. **Real-time Pipeline** - Multi-stage processing
5. **Offline-First** - Cache + sync
6. **Error Handling** - Retry logic
7. **Performance** - Batching, caching, keys
8. **Testing** - Unit + UI tests
9. **Dependency Injection** - Hilt
10. **State Management** - StateFlow + ViewModel

### 📂 Complete Project Structure
```
RealtimeTransactionPipeline/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── kotlin/
│   │   │   │   ├── presentation/
│   │   │   │   │   ├── ui/
│   │   │   │   │   │   ├── screens/
│   │   │   │   │   │   │   ├── AuthScreen.kt
│   │   │   │   │   │   │   ├── DashboardScreen.kt
│   │   │   │   │   │   │   ├── TransactionListScreen.kt
│   │   │   │   │   │   │   ├── SendTransactionScreen.kt
│   │   │   │   │   │   │   ├── TransactionDetailScreen.kt
│   │   │   │   │   │   │   └── SettingsScreen.kt
│   │   │   │   │   │   ├── components/
│   │   │   │   │   │   │   ├── atoms/ (10+ components)
│   │   │   │   │   │   │   ├── molecules/ (8+ components)
│   │   │   │   │   │   │   └── organisms/ (6+ components)
│   │   │   │   │   │   ├── navigation/
│   │   │   │   │   │   │   └── AppNavigation.kt
│   │   │   │   │   │   └── theme/
│   │   │   │   │   │       ├── Color.kt
│   │   │   │   │   │       ├── Type.kt
│   │   │   │   │   │       └── DesignTokens.kt
│   │   │   │   │   └── viewmodel/
│   │   │   │   │       ├── AuthViewModel.kt
│   │   │   │   │       ├── TransactionViewModel.kt
│   │   │   │   │       ├── DashboardViewModel.kt
│   │   │   │   │       └── SettingsViewModel.kt
│   │   │   │   ├── domain/
│   │   │   │   │   ├── models/
│   │   │   │   │   │   ├── Transaction.kt
│   │   │   │   │   │   ├── User.kt
│   │   │   │   │   │   └── DashboardData.kt
│   │   │   │   │   ├── repository/
│   │   │   │   │   │   ├── TransactionRepository.kt
│   │   │   │   │   │   ├── AuthRepository.kt
│   │   │   │   │   │   └── UserRepository.kt
│   │   │   │   │   └── usecase/
│   │   │   │   │       ├── GetTransactionsUseCase.kt
│   │   │   │   │       ├── ProcessTransactionUseCase.kt
│   │   │   │   │       ├── SearchTransactionsUseCase.kt
│   │   │   │   │       └── SyncQueueUseCase.kt
│   │   │   │   ├── data/
│   │   │   │   │   ├── local/
│   │   │   │   │   │   ├── AppDatabase.kt
│   │   │   │   │   │   ├── entity/
│   │   │   │   │   │   │   ├── TransactionEntity.kt
│   │   │   │   │   │   │   └── SyncQueueEntity.kt
│   │   │   │   │   │   ├── dao/
│   │   │   │   │   │   │   ├── TransactionDao.kt
│   │   │   │   │   │   │   └── SyncQueueDao.kt
│   │   │   │   │   │   └── converters/
│   │   │   │   │   ├── remote/
│   │   │   │   │   │   ├── TransactionApiService.kt
│   │   │   │   │   │   ├── dto/
│   │   │   │   │   │   │   └── TransactionDto.kt
│   │   │   │   │   │   └── websocket/
│   │   │   │   │   │       └── TransactionWebSocket.kt
│   │   │   │   │   ├── repository/
│   │   │   │   │   │   ├── TransactionRepositoryImpl.kt
│   │   │   │   │   │   └── extensions/
│   │   │   │   │   │       ├── FlowExtensions.kt
│   │   │   │   │   │       └── RepositoryExtensions.kt
│   │   │   │   │   └── mapper/
│   │   │   │   │       └── TransactionMapper.kt
│   │   │   │   ├── di/
│   │   │   │   │   ├── RepositoryModule.kt
│   │   │   │   │   ├── DatabaseModule.kt
│   │   │   │   │   ├── NetworkModule.kt
│   │   │   │   │   └── UseCaseModule.kt
│   │   │   │   ├── util/
│   │   │   │   │   ├── CacheManager.kt
│   │   │   │   │   ├── SyncQueueManager.kt
│   │   │   │   │   └── Logger.kt
│   │   │   │   └── MainActivity.kt
│   │   │   └── AndroidManifest.xml
│   │   ├── test/
│   │   │   └── kotlin/
│   │   │       ├── viewmodel/
│   │   │       │   ├── TransactionViewModelTest.kt
│   │   │       │   └── DashboardViewModelTest.kt
│   │   │       ├── repository/
│   │   │       │   └── TransactionRepositoryTest.kt
│   │   │       └── usecase/
│   │   │           └── ProcessTransactionUseCaseTest.kt
│   │   └── androidTest/
│   │       └── kotlin/
│   │           ├── screens/
│   │           │   ├── TransactionListScreenTest.kt
│   │           │   └── SendTransactionScreenTest.kt
│   │           └── components/
│   │               └── TransactionCardTest.kt
│   └── build.gradle.kts
├── gradle/
├── README.md
├── PROJECT_STRUCTURE.md
├── ARCHITECTURE.md
└── settings.gradle.kts
```

### 📋 Implementation Phases

#### **PHASE 1: Foundation (Days 1-2)**
- [ ] Setup Hilt DI modules
- [ ] Create all models (domain layer)
- [ ] Setup Room database
- [ ] Create repository interfaces

#### **PHASE 2: Data Layer (Day 3)**
- [ ] Implement repositories
- [ ] Create sync queue manager
- [ ] Build Flow operators
- [ ] Setup Retrofit (mock API)

#### **PHASE 3: Domain Layer (Day 4)**
- [ ] Write all use cases
- [ ] Add business logic & validators
- [ ] Create mappers (Entity ↔ Domain)

#### **PHASE 4: Presentation Layer (Day 5-6)**
- [ ] Build all ViewModels
- [ ] Create composition components (Atoms, Molecules, Organisms)
- [ ] Build screens (Auth, Dashboard, Transactions)
- [ ] Implement navigation

#### **PHASE 5: Polish & Testing (Day 7)**
- [ ] Error handling UI
- [ ] Loading & empty states
- [ ] Write unit tests
- [ ] Manual QA testing
- [ ] Performance optimization

### ✅ Checklist
- [ ] All 3 layers complete
- [ ] All screens working
- [ ] Components reusable
- [ ] Navigation complete
- [ ] Offline-first working
- [ ] Sync queue functional
- [ ] Error handling comprehensive
- [ ] Unit tests passing
- [ ] UI tests passing
- [ ] Performance optimized
- [ ] Dark mode working
- [ ] README complete

### 📦 Final Deliverable
```
GitHub Repository with:
✅ Complete Real-Time Transaction Pipeline app
✅ Production-ready code
✅ Clean Architecture implementation
✅ Atomic Design components
✅ Comprehensive error handling
✅ Offline-first with sync
✅ Test suite (unit + UI)
✅ Complete documentation
✅ README with setup instructions
✅ Architecture diagrams
✅ Deployment ready
```

### 🧪 Quality Assurance
- [ ] All features working
- [ ] No crashes
- [ ] Smooth animations
- [ ] Fast loading
- [ ] Offline mode works
- [ ] Data persists correctly
- [ ] Error messages helpful
- [ ] Code is clean & commented
- [ ] Tests pass
- [ ] Ready for production

### 📚 Resources
- All previous projects' resources
- [Android Architecture Components](https://developer.android.com/guide/components)
- [Testing Architecture Components](https://developer.android.com/training/testing/architecture-components)

### ⏱️ Time Allocation
```
Foundation (Phase 1): 4 hours
Data Layer (Phase 2): 3 hours
Domain Layer (Phase 3): 2 hours
Presentation Layer (Phase 4): 5 hours
Polish & Testing (Phase 5): 2 hours
TOTAL: 9 hours
```

---

# 📊 OVERALL TIMELINE

```
Week 1: Atomic Design (PROJECT 1)
├─ 2-3 hours hands-on coding
├─ Videos 1-6 (15 min each = 1.5 hrs total)
└─ Deliverable: Component Library

Week 2: Clean Architecture (PROJECT 2)
├─ 3-4 hours hands-on coding
├─ Videos 7-11 (12-15 min each = 1.25 hrs total)
└─ Deliverable: Todo App

Week 3-4: Jetpack Compose (PROJECT 3)
├─ 5-6 hours hands-on coding
├─ Videos 12-17 (12-15 min each = 1.5 hrs total)
└─ Deliverable: Chat UI

Week 5: System Design (PROJECT 4)
├─ 6-8 hours hands-on coding
├─ Videos 18-22 (15 min each = 1.25 hrs total)
└─ Deliverable: Transaction App (Offline-first)

Week 6-7: Capstone (PROJECT 5)
├─ 8-10 hours hands-on coding
├─ Videos 23-25 (20-30 min = 1.33 hrs total)
├─ Interview prep
└─ Deliverable: Complete Production-Ready App

─────────────────────────────────
TOTAL: 25-32 hours coding + 6-7 hours videos = ~32-39 hours invested
```

---

# 🎯 SUCCESS CRITERIA

✅ **Complete all 5 projects**
✅ **Production-ready code quality**
✅ **Clean architecture implemented**
✅ **All tests passing**
✅ **Portfolio-ready deliverables**
✅ **Student can explain every pattern**
✅ **Ready for job interviews**

---

# 🚀 NEXT STEPS

1. **Download starter template** (Project 0)
2. **Start with Project 1** (Component Library)
3. **Follow guided videos** while coding
4. **Build incrementally** (each project builds on previous)
5. **Reference previous projects** as needed
6. **Push to GitHub** after each project
7. **Showcase in portfolio** after completion

---

**Created**: 2026 May 31  
**Course**: Real-Time Transaction Pipeline  
**Format**: 5 Progressive Learning Projects  
**Total Hours**: 32-39 hours  
**Difficulty**: Beginner → Advanced  
**Outcome**: Production-ready Android application + Interview-ready portfolio

