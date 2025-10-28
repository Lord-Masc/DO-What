package com.example.samachar.presentation.home
import com.example.samachar.R
import com.example.samachar.presentation.common.SearchBar
import com.example.samachar.presentation.common.ArticlesList




import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.compose.LazyPagingItems
import com.example.samachar.domain.model.Article
import com.example.samachar.presentation.Dimens.MediumPadding1

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun HomeScreen(
    article: LazyPagingItems<Article>,
    navigateToSearch:()->Unit,
    navigateToDetails: (Article) -> Unit
){
    val title by remember{
        derivedStateOf {
            if (article.itemCount>10){
                article.itemSnapshotList.items
                    .slice(IntRange(start = 0, endInclusive = 9))
                    .joinToString(separator = " \uD83D\uDFE5 ") { it.title }

            }else{
                ""
            }
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = MediumPadding1)
            .statusBarsPadding()
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_logo),
            contentDescription = null,
            modifier = Modifier
                .width(150.dp)
                .height(30.dp)
                .padding(horizontal = MediumPadding1)
        )

        Spacer(modifier = Modifier.height(MediumPadding1))

        SearchBar(
            text = "",
            readOnly = true,
            onValueChange = {},
            onClick = {
                navigateToSearch()
            },
            onSearch = {}
        )


        Spacer(modifier = Modifier.height(MediumPadding1))

        Text(
            text = title,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = MediumPadding1),

            maxLines = 1,
            overflow = TextOverflow.Visible,
            fontSize = 12.sp,
            color = colorResource(id = R.color.placeholder)
        )


        Spacer(modifier = Modifier.height(MediumPadding1))

        ArticlesList(
            modifier = Modifier.padding(horizontal = MediumPadding1),
            articles = article,
            onClick = navigateToDetails
        )


    }
}


