
# PEEBOA TELEX
## Project Rules and Development Specification

**App name:** Peeboa TeleX  
**Package name:** com.peeboa.telex  
**Tagline:** Your conversations. Your control.

## 1. Project Objective
Build a native Android messaging application connected to Telegram using the official Telegram API and TDLib.

The application must support my existing Telegram account, business conversations, contacts, groups and channels.

## 2. Main Protection System

Create a feature called Discovery Protection.

When ON:
- Block opening new public channels.
- Block opening new public groups.
- Block joining new channels.
- Block joining new groups.
- Block channel previews.
- Block group previews.
- Block invite links.
- Block t.me links leading to new groups or channels.
- Block pasted and forwarded group/channel links.
- Block search results that lead to unapproved communities.
- Block external links that attempt to open unapproved communities.

Restrictions must be enforced in application logic, not just by hiding interface buttons.

## 3. Existing Communities
- Existing joined channels remain accessible.
- Existing joined groups remain accessible.
- Existing private conversations remain accessible.
- Business messaging must continue working.
- Existing approved communities must not be accidentally removed.

Create a local approved-chat list using Telegram chat IDs.

## 4. Temporary Unlock
When I deliberately disable Discovery Protection:
- Allow access to new groups and channels.
- Allow joining new communities.
- Show a visible unlock status.
- Allow a configurable unlock duration.
- Automatically enable protection again when the duration expires.
- Add newly joined communities to the approved list when protection is restored.

## 5. PIN Security
- Require a PIN to disable protection.
- Require a PIN to change security settings.
- Allow PIN changes.
- Store PIN verification data securely.
- Provide a safe recovery process.

## 6. User Interface
Create a premium, modern Android interface.

Main sections:
- Chats
- Contacts
- Calls
- Approved Communities
- Discovery Protection
- Settings

The interface must be mobile-first and easy to navigate.

## 7. Content Filtering
Make NSFW filtering an optional future module:
- Images
- Videos
- GIFs
- Stickers
- Text and links

Do not claim content detection works until it has been implemented and tested.

## 8. Privacy and Security
- Never hardcode API credentials in public source code.
- Never expose API hashes, login codes or session data.
- Store sensitive local information securely.
- Do not upload private conversations to external moderation services without consent.
- Never send messages without user approval.

## 9. Technical Requirements
- Kotlin
- Native Android
- Official Telegram TDLib
- Local database for settings and approved communities.
- Reliable session persistence.
- Error handling and recovery.
- Offline handling.
- Automated Android APK build workflow.

## 10. Testing Requirements
Test:
- Existing private chats.
- Existing business groups.
- Existing channels.
- New public channel links.
- New public group links.
- Invite links.
- Forwarded links.
- Pasted links.
- Search and previews.
- Temporary unlocking.
- Automatic relocking.
- PIN protection.

Do not claim that every entry route is blocked until each has been tested.

## 11. Important Limitations
Discovery Protection applies inside Peeboa TeleX, not automatically to other Telegram clients.

Official Telegram app locking requires a separate Android-level protection mechanism. Do not pretend that this app can forcibly control another app without appropriate Android permissions or device-management support.

Some Telegram content types and API operations may have compatibility limitations. Document them honestly.

## 12. Development Instructions
Build the application in stages.

First establish a working TDLib connection and basic messaging.

Then implement Discovery Protection.

Then implement PIN protection and temporary unlocking.

Finally add optional NSFW filtering and additional features.

Preserve existing account data and avoid destructive database migrations.

Do not create fake functionality or placeholder buttons presented as working features.

Document every incomplete feature honestly.
