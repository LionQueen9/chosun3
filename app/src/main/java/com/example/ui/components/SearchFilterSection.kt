package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.SillokDataPresets
import com.example.model.SearchFilter
import com.example.ui.theme.*

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun SearchFilterSection(
    filterState: SearchFilter,
    onQueryChange: (String) -> Unit,
    onSearchExecute: () -> Unit,
    onKingSelect: (String) -> Unit,
    onYearRangeChange: (Int, Int) -> Unit,
    onSearchTypeChange: (String) -> Unit,
    onQuickTagSelect: (String) -> Unit
) {
    var isFilterPanelExpanded by remember { mutableStateOf(false) }
    var isKingDropdownExpanded by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current

    val quickTags = listOf(
        "훈민정음", "임진왜란", "규장각", "수원 화성", "병자호란",
        "측우기", "한양", "거북선", "사도세자", "탕평책"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        shape = RoundedCornerShape(12.dp),
        color = DarkSurface,
        border = androidx.compose.foundation.BorderStroke(1.dp, DarkBorder),
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(12.dp)) {

            // --- Keyword Input Row ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = filterState.query,
                    onValueChange = onQueryChange,
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("실록 키워드 검색 (예: 훈민정음, 이순신, 화성)", color = TextMuted) },
                    singleLine = true,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "검색",
                            tint = AccentBlue
                        )
                    },
                    trailingIcon = {
                        if (filterState.query.isNotEmpty()) {
                            IconButton(onClick = { onQueryChange("") }) {
                                Icon(Icons.Default.Clear, contentDescription = "지우기", tint = TextMuted)
                            }
                        }
                    },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(
                        onSearch = {
                            focusManager.clearFocus()
                            onSearchExecute()
                        }
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AccentBlue,
                        unfocusedBorderColor = DarkBorderVariant,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    ),
                    shape = RoundedCornerShape(8.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        focusManager.clearFocus()
                        onSearchExecute()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AccentBlue, contentColor = OnAccentBlue),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("검색", fontWeight = FontWeight.Bold)
                }

                IconButton(
                    onClick = { isFilterPanelExpanded = !isFilterPanelExpanded }
                ) {
                    Icon(
                        imageVector = Icons.Default.Tune,
                        contentDescription = "상세 필터",
                        tint = if (isFilterPanelExpanded) AccentBlue else TextPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // --- Quick Filter Badge Summary Row ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Selected King Pill
                    Box(modifier = Modifier.clickable { isKingDropdownExpanded = true }) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = DarkSurfaceVariant,
                            border = androidx.compose.foundation.BorderStroke(1.dp, AccentBlue.copy(alpha = 0.5f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.FilterList,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp),
                                    tint = AccentBlue
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "왕: ${filterState.selectedKing}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                            }
                        }

                        DropdownMenu(
                            expanded = isKingDropdownExpanded,
                            onDismissRequest = { isKingDropdownExpanded = false },
                            modifier = Modifier.background(DarkSurfaceVariant)
                        ) {
                            DropdownMenuItem(
                                text = { Text("전체 왕 (1392~1910년)", color = TextPrimary) },
                                onClick = {
                                    onKingSelect("전체 왕")
                                    isKingDropdownExpanded = false
                                }
                            )
                            SillokDataPresets.JOSEON_KINGS.forEach { king ->
                                DropdownMenuItem(
                                    text = { Text("${king.name} (${king.reignPeriod})", color = TextPrimary) },
                                    onClick = {
                                        onKingSelect(king.name)
                                        isKingDropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Year Range Pill
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = DarkSurfaceVariant,
                        border = androidx.compose.foundation.BorderStroke(1.dp, JoseonGold.copy(alpha = 0.6f))
                    ) {
                        Text(
                            text = "서기 ${filterState.startYear}년 ~ ${filterState.endYear}년",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = JoseonGold
                        )
                    }
                }

                // Search Type Toggle (국역 / 원문)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (filterState.searchType == "k") AccentBlue else DarkSurfaceVariant)
                            .clickable { onSearchTypeChange("k") }
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "국역",
                            color = if (filterState.searchType == "k") OnAccentBlue else TextSecondary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(2.dp))

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (filterState.searchType == "w") AccentBlue else DarkSurfaceVariant)
                            .clickable { onSearchTypeChange("w") }
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "원문(漢文)",
                            color = if (filterState.searchType == "w") OnAccentBlue else TextSecondary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // --- Expandable Detailed Filter Panel ---
            AnimatedVisibility(visible = isFilterPanelExpanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                        .background(
                            color = DarkBackground,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(12.dp)
                ) {
                    Text(
                        text = "⏳ 서기 연도 및 연표 필터링 (${filterState.startYear}년 ~ ${filterState.endYear}년)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        fontFamily = FontFamily.Serif,
                        color = TextPrimary
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    RangeSlider(
                        value = filterState.startYear.toFloat()..filterState.endYear.toFloat(),
                        onValueChange = { range ->
                            onYearRangeChange(range.start.toInt(), range.endInclusive.toInt())
                        },
                        valueRange = 1392f..1910f,
                        steps = 50,
                        colors = SliderDefaults.colors(
                            thumbColor = AccentBlue,
                            activeTrackColor = AccentBlue,
                            inactiveTrackColor = DarkBorder
                        )
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("1392년 (태조 건국)", fontSize = 11.sp, color = TextMuted)
                        Text("1592년 (임진왜란)", fontSize = 11.sp, color = TextMuted)
                        Text("1776년 (정조 즉위)", fontSize = 11.sp, color = TextMuted)
                        Text("1910년 (순종)", fontSize = 11.sp, color = TextMuted)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // --- Quick Search Keyword Tags ---
            Text(
                text = "주요 실록 키워드 🏷️",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(4.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                quickTags.forEach { tag ->
                    val isSelected = filterState.query == tag
                    FilterChip(
                        selected = isSelected,
                        onClick = { onQuickTagSelect(tag) },
                        label = { Text(tag, fontSize = 11.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = AccentBlue,
                            selectedLabelColor = OnAccentBlue,
                            containerColor = DarkSurfaceVariant,
                            labelColor = TextPrimary
                        )
                    )
                }
            }
        }
    }
}
