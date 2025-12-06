# Minecraft Manhunt Plugin

Minecraft 1.21.10 버전을 위한 Spigot 플러그인입니다.  
러너 팀이 헌터 팀으로부터 도망치는 게임 모드입니다.

##  주요 기능

###  게임 시스템
- **역할 시스템**: 러너(Runner), 헌터(Hunter), 관전자(Spectator), 사망자(Deceased) 4가지 역할
- **게임 상태 관리**: 대기(WAITING), 진행중(RUNNING), 일시정지(PAUSED), 종료(ENDED)
- **자동 타이머**: 설정된 시간(기본 30분) 내에 러너가 생존하면 승리
- **목숨 시스템**: 헌터는 3목숨, 러너는 1목숨 (설정 가능)

###  플레이어 관리
- 게임 중 역할 변경 및 전환
- 플레이어 사망 시 자동으로 사망자 팀으로 전환
- 팀별 채팅 필터링

###  게임 규칙
- 같은 팀 간 피해 불가
- 사망자 팀은 블록 파괴 불가
- 러너는 게임 시작 후 5분간 무적 상태
- 시간 초과 시 러너 팀 자동 승리

###  GUI 시스템
- 인벤토리 기반 메뉴
- 역할 선택 UI (색상 코드: 빨강=러너, 파랑=헌터, 회색=관전자)

###  설정 시스템
- YAML 기반 게임 설정
- 월드보더 지원
- 게임 시간, 목숨 수 커스터마이징

##  설치 방법

### 1. 빌드
``ash
mvn clean package
``

### 2. 플러그인 설치
생성된 	arget/minecraft-manhunt-1.0.0.jar 파일을 서버의 plugins 폴더에 복사합니다.

### 3. 서버 시작
``ash
java -Xmx1024M -Xms1024M -jar spigot-1.21.10.jar nogui
``

플러그인이 로드되면 자동으로 config.yml이 생성됩니다.

##  명령어

| 명령어 | 설명 | 권한 |
|--------|------|------|
| /manhunt help | 명령어 도움말 | 누구나 |
| /manhunt join | 게임에 참가 | play |
| /manhunt leave | 게임에서 탈퇴 | play |
| /manhunt role <역할> | 역할 변경 (runner/hunter/spectator) | play |
| /manhunt list | 참가 플레이어 목록 | play |
| /manhunt status | 게임 상태 및 남은 시간 확인 | play |
| /manhunt start | 게임 시작 | admin |
| /manhunt stop | 게임 종료 | admin |
| /manhunt pause | 게임 일시정지 | admin |
| /manhunt resume | 게임 재개 | admin |
| /manhunt reset | 게임 초기화 | admin |
| /manhunt config | 설정 확인/변경 | config |
| /manhunt menu | 역할 선택 메뉴 | play |

##  설정 (config.yml)

``yaml
game:
  duration: 30                    # 게임 지속 시간 (분)
  hunter_default_lives: 3         # 헌터 기본 목숨
  runner_default_lives: 1         # 러너 기본 목숨
  
  world_border:
    enabled: true                 # 월드보더 활성화
    size: 1000                    # 월드보더 크기
    center_x: 0                   # 중심 X 좌표
    center_z: 0                   # 중심 Z 좌표

chat:
  deceased_chat_enabled: true     # 사망자 팀 채팅 필터링
  team_chat_enabled: true         # 팀 채팅 활성화

features:
  show_game_timer: true           # 게임 시간 표시
  show_player_list: true          # 플레이어 목록 표시
  show_statistics: true           # 게임 통계 표시
  show_warnings: true             # 경고 알림 활성화
``

##  게임 플레이 예시

### 게임 시작 절차
``
1. 관리자: /manhunt start
2. 플레이어들: /manhunt menu (역할 선택)
3. 게임 시작: 러너는 5분 무적, 헌터는 추격 시작
4. 30분 경과 또는 러너 모두 사망 시 게임 종료
``

### 승리 조건
- **러너 팀 승리**: 30분 동안 생존
- **헌터 팀 승리**: 모든 러너를 사망시킴

##  파일 구조

``
src/main/java/com/example/manhunt/
 ManhuntPlugin.java              # 메인 플러그인 클래스
 ManhuntCommand.java             # 명령어 처리
 ManhuntListener.java            # 기본 이벤트 핸들러

 player/                         # 플레이어 시스템
    PlayerRole.java             # 역할 열거형
    ManhuntPlayer.java          # 플레이어 데이터 래퍼
    PlayerManager.java          # 플레이어 관리
    HunterData.java             # 헌터 데이터
    RunnerData.java             # 러너 데이터

 game/                           # 게임 시스템
    GameState.java              # 게임 상태 열거형
    GameSession.java            # 게임 세션 정보
    GameManager.java            # 게임 관리
    GameTimer.java              # 게임 타이머

 config/                         # 설정 시스템
    GameConfig.java             # 설정 데이터
    ConfigManager.java          # 설정 관리

 listener/                       # 이벤트 리스너
    PlayerEventListener.java    # 플레이어 이벤트 (참가/탈퇴/사망)
    PlayerDamageListener.java   # 피해 처리
    BlockBreakListener.java     # 블록 파괴 제한
    ChatListener.java           # 채팅 필터링

 gui/                            # GUI 시스템
    MainMenu.java               # 메인 메뉴
    InventoryClickListener.java # 메뉴 클릭 처리
    MenuManager.java            # 메뉴 관리

 chat/                           # 채팅 시스템
    ChatListener.java           # 채팅 이벤트 처리

 util/                           # 유틸리티
     MessageUtil.java            # 메시지 전송
     ColorUtil.java              # 색상 코드
     LocationUtil.java           # 위치 관련 유틸
     PermissionUtil.java         # 권한 확인
``

##  요구사항

- **Java**: 21 이상
- **Spigot**: 1.21.10 이상
- **Maven**: 3.6 이상

##  빌드 및 배포

### 개발 환경 빌드
``ash
mvn clean compile
``

### 프로덕션 빌드
``ash
mvn clean package -DskipTests
``

생성되는 JAR 파일: 	arget/minecraft-manhunt-1.0.0.jar

##  문제 해결

### 플러그인이 로드되지 않음
- Spigot 1.21.1 버전 확인
- Java 21 이상 확인
- 콘솔에 에러 메시지 확인

### 명령어가 작동하지 않음
- 권한 확인 (/manhunt help 실행 가능한지 확인)
- 권한 플러그인 설정 확인 (OP 권한 또는 권한 플러그인 필요)

### 게임이 시작되지 않음
- 플레이어가 게임에 참가했는지 확인 (/manhunt list)
- 러너가 최소 1명 이상 있는지 확인

##  라이선스

이 플러그인은 개인 용도로 자유롭게 사용 및 수정할 수 있습니다.

##  개발자 정보

- **버전**: 1.0.0
- **개발 환경**: Java 21, Spigot 1.21.10
- **빌드 시스템**: Maven
