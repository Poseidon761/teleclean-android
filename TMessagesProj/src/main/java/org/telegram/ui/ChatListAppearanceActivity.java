package org.telegram.ui;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public class ChatListAppearanceActivity extends UniversalFragment {
    private static final int SHOW_FOLDERS = 1;
    private static final int PRIVATE_CHATS = 2;
    private static final int GROUPS = 3;
    private static final int CHANNELS = 4;
    private static final int[] STYLES = {
        R.string.TeleCleanUnreadCount, R.string.TeleCleanUnreadCompact,
        R.string.TeleCleanUnreadDot, R.string.TeleCleanUnreadHidden
    };

    @Override
    protected CharSequence getTitle() {
        return getString(R.string.TeleCleanChatList);
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asCheck(SHOW_FOLDERS, getString(R.string.TeleCleanShowFolders)).setChecked(SharedConfig.showChatFolders));
        items.add(UItem.asShadow(null));
        items.add(UItem.asButton(PRIVATE_CHATS, getString(R.string.TeleCleanPrivateChats), styleName(SharedConfig.privateUnreadStyle)));
        items.add(UItem.asButton(GROUPS, getString(R.string.TeleCleanGroups), styleName(SharedConfig.groupUnreadStyle)));
        items.add(UItem.asButton(CHANNELS, getString(R.string.TeleCleanChannels), styleName(SharedConfig.channelUnreadStyle)));
        items.add(UItem.asShadow(null));
    }

    private static String styleName(int style) {
        return getString(STYLES[style >= 0 && style < STYLES.length ? style : 0]);
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        if (item.id == SHOW_FOLDERS) {
            SharedConfig.showChatFolders = !SharedConfig.showChatFolders;
            preferences().edit().putBoolean("showChatFolders", SharedConfig.showChatFolders).apply();
            updateChatList();
        } else if (item.id == PRIVATE_CHATS || item.id == GROUPS || item.id == CHANNELS) {
            CharSequence[] options = new CharSequence[STYLES.length];
            for (int i = 0; i < options.length; i++) {
                options[i] = styleName(i);
            }
            showDialog(new AlertDialog.Builder(getParentActivity(), getResourceProvider())
                .setTitle(item.text)
                .setItems(options, (dialog, style) -> setStyle(item.id, style))
                .setNegativeButton(getString(R.string.Cancel), null)
                .create());
        }
    }

    private void setStyle(int chatType, int style) {
        SharedPreferences.Editor editor = preferences().edit();
        if (chatType == PRIVATE_CHATS) {
            SharedConfig.privateUnreadStyle = style;
            editor.putInt("privateUnreadStyle", style);
        } else if (chatType == GROUPS) {
            SharedConfig.groupUnreadStyle = style;
            editor.putInt("groupUnreadStyle", style);
        } else {
            SharedConfig.channelUnreadStyle = style;
            editor.putInt("channelUnreadStyle", style);
        }
        editor.apply();
        updateChatList();
    }

    private void updateChatList() {
        listView.adapter.update(true);
        for (int account = 0; account < UserConfig.MAX_ACCOUNT_COUNT; account++) {
            if (UserConfig.getInstance(account).isClientActivated()) {
                NotificationCenter.getInstance(account).postNotificationName(NotificationCenter.updateInterfaces, 0);
            }
        }
    }

    private static SharedPreferences preferences() {
        return ApplicationLoader.applicationContext.getSharedPreferences("mainconfig", Context.MODE_PRIVATE);
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}
