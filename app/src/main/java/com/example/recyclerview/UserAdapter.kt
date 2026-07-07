import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerview.User
import com.example.recyclerview.databinding.ItemFlagBinding

class UserAdapter(private val userList: List<User>): RecyclerView.Adapter<UserAdapter.UserViewHolder>(){
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):UserViewHolder{
        val binding = ItemFlagBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val currentUser =userList[position]

        holder.bindig.userName.text = currentUser.name
        holder.bindig.phoneNum.text = currentUser.number
        holder.bindig.profileImage.setImageResource(currentUser.image)
        holder.bindig.title.text = currentUser.title

    }

    override fun getItemCount(): Int {
        return userList.size
    }

    inner class UserViewHolder(val bindig: ItemFlagBinding): RecyclerView.ViewHolder(bindig.root)
}